package ro.florarie.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ro.florarie.entity.*;
import ro.florarie.repository.CategoryRepository;
import ro.florarie.repository.CouponRepository;
import ro.florarie.repository.ProductRepository;
import ro.florarie.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CouponRepository couponRepository;

    @Override
    public void run(String... args) {
        seedUsers();
        seedCoupons();
        if (categoryRepository.count() > 0) {
            return;
        }

        Category buchete = categoryRepository.save(Category.builder()
                .name("Buchete de flori")
                .slug("buchete-de-flori")
                .description("Buchete proaspete lucrate manual cu flori de sezon.")
                .build());

        Category aranjamente = categoryRepository.save(Category.builder()
                .name("Aranjamente florale")
                .slug("aranjamente-florale")
                .description("Cutii elegante, coșuri și aranjamente pentru evenimente speciale.")
                .build());

        Category plante = categoryRepository.save(Category.builder()
                .name("Plante de apartament")
                .slug("plante-de-apartament")
                .description("Plante verzi și cu flori în ghiveci, ușor de îngrijit.")
                .build());

        List<Product> products = List.of(
                // --- Buchete de flori (5) ---
                Product.builder()
                        .category(buchete)
                        .name("Buchet Trandafiri Roșii Clasic")
                        .slug("buchet-trandafiri-rosii-clasic")
                        .description("15 trandafiri roșii catifelați, finisați cu verdeață eucalipt și panglică din satin.")
                        .price(new BigDecimal("189.00"))
                        .previousPrice30d(new BigDecimal("220.00"))
                        .stock(12)
                        .imageUrl("https://images.unsplash.com/photo-1518709268805-4e9042af9f23?auto=format&fit=crop&w=800&q=80")
                        .featured(true)
                        .build(),
                Product.builder()
                        .category(buchete)
                        .name("Buchet Lalele Pastel de Primăvară")
                        .slug("buchet-lalele-pastel")
                        .description("21 de lalele proaspete în nuanțe de roz pal, alb și galben unt.")
                        .price(new BigDecimal("145.00"))
                        .stock(18)
                        .imageUrl("https://images.unsplash.com/photo-1520763185298-1b434c919102?auto=format&fit=crop&w=800&q=80")
                        .featured(true)
                        .build(),
                Product.builder()
                        .category(buchete)
                        .name("Buchet Bujori Roz Parfum")
                        .slug("buchet-bujori-roz")
                        .description("9 bujori parfumați în nuanțe delicate de roz, legați în hârtie kraft natur.")
                        .price(new BigDecimal("249.00"))
                        .previousPrice30d(new BigDecimal("289.00"))
                        .stock(7)
                        .imageUrl("https://images.unsplash.com/photo-1563241527-3004b7be0ffd?auto=format&fit=crop&w=800&q=80")
                        .featured(true)
                        .build(),
                Product.builder()
                        .category(buchete)
                        .name("Buchet Floarea-Soarelui & Eucalipt")
                        .slug("buchet-floarea-soarelui")
                        .description("Buchet luminos cu 7 fire de floarea-soarelui și accente de eucalipt proaspăt.")
                        .price(new BigDecimal("135.00"))
                        .stock(10)
                        .imageUrl("https://images.unsplash.com/photo-1597848212624-a19eb35e2651?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(buchete)
                        .name("Buchet Flori de Câmp Boem")
                        .slug("buchet-flori-de-camp")
                        .description("Mix aerisit de mușețel, lavandă, frezii și flori de sezon în stil rustic.")
                        .price(new BigDecimal("159.00"))
                        .stock(15)
                        .imageUrl("https://images.unsplash.com/photo-1487530811176-3780de880c2d?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),

                // --- Aranjamente florale (5) ---
                Product.builder()
                        .category(aranjamente)
                        .name("Cutie Catifea cu Trandafiri Albi")
                        .slug("cutie-catifea-trandafiri-albi")
                        .description("Aranjament sofisticat în cutie cilindrică de catifea crem cu 19 trandafiri albi.")
                        .price(new BigDecimal("279.00"))
                        .previousPrice30d(new BigDecimal("319.00"))
                        .stock(8)
                        .imageUrl("https://images.unsplash.com/photo-1561181286-d3fee7d55364?auto=format&fit=crop&w=800&q=80")
                        .featured(true)
                        .build(),
                Product.builder()
                        .category(aranjamente)
                        .name("Coș Floral Grădină Engleză")
                        .slug("cos-floral-gradina-engleza")
                        .description("Coș împletit manual plin cu hortensii, miniroze și lisianthus în tonuri pastel.")
                        .price(new BigDecimal("295.00"))
                        .stock(6)
                        .imageUrl("https://images.unsplash.com/photo-1526047932273-341f2a7631f9?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(aranjamente)
                        .name("Aranjament Floral în Vas Ceramic")
                        .slug("aranjament-vas-ceramic")
                        .description("Compoziție modernă în vas ceramic minimalist cu ranunculus și eucalipt.")
                        .price(new BigDecimal("215.00"))
                        .stock(9)
                        .imageUrl("https://images.unsplash.com/photo-1508610048659-a06b669e3321?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(aranjamente)
                        .name("Cupolă cu Trandafir Criogenat")
                        .slug("cupola-trandafir-criogenat")
                        .description("Trandafir natural criogenat sub cupolă de sticlă, rezistent până la 5 ani.")
                        .price(new BigDecimal("199.00"))
                        .stock(14)
                        .imageUrl("https://images.unsplash.com/photo-1559563362-c667ba5f5480?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(aranjamente)
                        .name("Cutie Pătrată cu Hortensii Albastre")
                        .slug("cutie-hortensii-albastre")
                        .description("Aranjament bogat cu hortensii albastre, frezii albe și accente verzi.")
                        .price(new BigDecimal("259.00"))
                        .stock(5)
                        .imageUrl("https://images.unsplash.com/photo-1501004318641-b39e6451bec6?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),

                // --- Plante de apartament (5) ---
                Product.builder()
                        .category(plante)
                        .name("Orhidee Phalaenopsis Albă (2 Tije)")
                        .slug("orhidee-phalaenopsis-alba")
                        .description("Orhidee elegantă cu 2 tije florale, livrată în ghiveci ceramic alb.")
                        .price(new BigDecimal("129.00"))
                        .previousPrice30d(new BigDecimal("149.00"))
                        .stock(20)
                        .imageUrl("https://images.unsplash.com/photo-1566908829550-e6551b00979b?auto=format&fit=crop&w=800&q=80")
                        .featured(true)
                        .build(),
                Product.builder()
                        .category(plante)
                        .name("Monstera Deliciosa")
                        .slug("monstera-deliciosa")
                        .description("Plantă tropicală decorativă cu frunze decupate, înălțime aproximativă 65 cm.")
                        .price(new BigDecimal("165.00"))
                        .stock(11)
                        .imageUrl("https://images.unsplash.com/photo-1614594975525-e45190c55d0b?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(plante)
                        .name("Ficus Lyrata")
                        .slug("ficus-lyrata")
                        .description("Plantă de interior impunătoare cu frunze mari, ideală pentru living luminos.")
                        .price(new BigDecimal("185.00"))
                        .stock(8)
                        .imageUrl("https://images.unsplash.com/photo-1597055181300-e3633a917c9c?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(plante)
                        .name("Trio Plante Suculente în Ghiveci")
                        .slug("trio-plante-suculente")
                        .description("Set de 3 plante suculente diferite în ghivece ceramice minimaliste.")
                        .price(new BigDecimal("89.00"))
                        .stock(25)
                        .imageUrl("https://images.unsplash.com/photo-1459411552884-841db9b3cc2a?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build(),
                Product.builder()
                        .category(plante)
                        .name("Bonsai Ficus Ginseng")
                        .slug("bonsai-ficus-ginseng")
                        .description("Bonsai de interior ușor de întreținut, în vas ceramic glazurat.")
                        .price(new BigDecimal("175.00"))
                        .stock(4)
                        .imageUrl("https://images.unsplash.com/photo-1512428813834-c702c7702b78?auto=format&fit=crop&w=800&q=80")
                        .featured(false)
                        .build()
        );

        productRepository.saveAll(products);
    }
    private void seedUsers() {
        if (!userRepository.existsByEmail("admin@atelierbotanica.ro")) {
            userRepository.save(User.builder()
                    .fullName("Administrator Atelier Botanica")
                    .email("admin@atelierbotanica.ro")
                    .password(passwordEncoder.encode("Admin123!"))
                    .role(Role.ADMIN)
                    .build());
        }

        if (!userRepository.existsByEmail("client@atelierbotanica.ro")) {
            userRepository.save(User.builder()
                    .fullName("Maria Ionescu")
                    .email("client@atelierbotanica.ro")
                    .password(passwordEncoder.encode("Client123!"))
                    .role(Role.CLIENT)
                    .build());
        }
    }

    private void seedCoupons() {
        if (!couponRepository.existsByCodeIgnoreCase("BOTANICA10")) {
            couponRepository.save(Coupon.builder()
                    .code("BOTANICA10")
                    .discountType(DiscountType.PERCENTAGE)
                    .discountValue(new BigDecimal("10.00"))
                    .minOrderAmount(new BigDecimal("100.00"))
                    .maxUses(100)
                    .expiresAt(LocalDateTime.now().plusMonths(6))
                    .active(true)
                    .build());
        }

        if (!couponRepository.existsByCodeIgnoreCase("FLORARIE30")) {
            couponRepository.save(Coupon.builder()
                    .code("FLORARIE30")
                    .discountType(DiscountType.FIXED)
                    .discountValue(new BigDecimal("30.00"))
                    .minOrderAmount(new BigDecimal("150.00"))
                    .maxUses(50)
                    .expiresAt(LocalDateTime.now().plusMonths(6))
                    .active(true)
                    .build());
        }
    }
}

