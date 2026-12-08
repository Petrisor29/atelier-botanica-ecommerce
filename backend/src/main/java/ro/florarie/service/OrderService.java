package ro.florarie.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ro.florarie.dto.CreateOrderRequest;
import ro.florarie.dto.OrderItemRequest;
import ro.florarie.dto.OrderItemResponse;
import ro.florarie.dto.OrderResponse;
import ro.florarie.entity.*;
import ro.florarie.repository.OrderRepository;
import ro.florarie.repository.ProductRepository;
import ro.florarie.repository.UserRepository;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("250.00");
    private static final BigDecimal STANDARD_SHIPPING_COST = new BigDecimal("25.00");

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CouponService couponService;

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request, String userEmail) {
        User user = null;
        if (userEmail != null) {
            user = userRepository.findByEmail(userEmail).orElse(null);
        }

        Order order = Order.builder()
                .orderNumber(generateOrderNumber())
                .user(user)
                .customerName(request.customerName().trim())
                .customerEmail(request.customerEmail().trim())
                .customerPhone(request.customerPhone().trim())
                .shippingAddress(request.shippingAddress().trim())
                .deliveryMethod(request.deliveryMethod().trim())
                .paymentMethod(request.paymentMethod().trim())
                .status(OrderStatus.NOUA)
                .build();

        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : request.items()) {
            Product product = productRepository.findById(itemReq.productId())
                    .filter(Product::getActive)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Produsul cu ID " + itemReq.productId() + " nu exista sau nu este disponibil."
                    ));

            if (product.getStock() < itemReq.quantity()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Stoc insuficient pentru produsul: " + product.getName()
                                + " (disponibil: " + product.getStock() + ")."
                );
            }

            // Scade stocul disponibil
            product.setStock(product.getStock() - itemReq.quantity());
            productRepository.save(product);

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .productName(product.getName())
                    .unitPrice(product.getPrice())
                    .quantity(itemReq.quantity())
                    .build();

            order.addItem(orderItem);

            BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity()));
            subtotal = subtotal.add(lineTotal);
        }

        BigDecimal discountAmount = BigDecimal.ZERO;
        String appliedCouponCode = null;

        if (request.couponCode() != null && !request.couponCode().isBlank()) {
            discountAmount = couponService.applyCouponForOrder(request.couponCode(), subtotal);
            appliedCouponCode = request.couponCode().trim().toUpperCase();
        }

        BigDecimal discountedSubtotal = subtotal.subtract(discountAmount);
        BigDecimal shippingCost = calculateShippingCost(request.deliveryMethod(), discountedSubtotal);
        BigDecimal total = discountedSubtotal.add(shippingCost);

        order.setSubtotal(subtotal);
        order.setCouponCode(appliedCouponCode);
        order.setDiscountAmount(discountAmount);
        order.setShippingCost(shippingCost);
        order.setTotal(total);

        Order savedOrder = orderRepository.save(order);
        return toOrderResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderByNumber(String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Comanda " + orderNumber + " nu a fost gasita."
                ));
        return toOrderResponse(order);
    }

    private BigDecimal calculateShippingCost(String deliveryMethod, BigDecimal subtotal) {
        if ("RIDICARE_FLORARIE".equalsIgnoreCase(deliveryMethod)) {
            return BigDecimal.ZERO;
        }
        if (subtotal.compareTo(FREE_SHIPPING_THRESHOLD) >= 0) {
            return BigDecimal.ZERO;
        }
        return STANDARD_SHIPPING_COST;
    }

    private String generateOrderNumber() {
        String randomPart = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "AB-" + Year.now().getValue() + "-" + randomPart;
    }

    public OrderResponse toOrderResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getProduct().getId(),
                        item.getProductName(),
                        item.getUnitPrice(),
                        item.getQuantity(),
                        item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getOrderNumber(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getCustomerPhone(),
                order.getShippingAddress(),
                order.getDeliveryMethod(),
                order.getPaymentMethod(),
                order.getStatus(),
                order.getSubtotal(),
                order.getCouponCode(),
                order.getDiscountAmount(),
                order.getShippingCost(),
                order.getTotal(),
                order.getCreatedAt(),
                itemResponses
        );
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersForUser(String userEmail) {
        return orderRepository.findByUserEmailOrderByCreatedAtDesc(userEmail).stream()
                .map(this::toOrderResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toOrderResponse)
                .toList();
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Comanda cu ID " + orderId + " nu a fost gasita."
                ));
        order.setStatus(newStatus);
        return toOrderResponse(orderRepository.save(order));
    }
}