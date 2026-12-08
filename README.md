# Atelier Botanica - Full-Stack E-Commerce Platform

Aplicatie web full-stack de tip magazin online pentru o florarie (brand fictiv *Atelier Botanica*), construita cu Spring Boot, React si PostgreSQL.

- **Autor:** Petrisor-Constantin Gainaru-Balaci
- **Live Demo:** *(in curs de publicare)*

## Tehnologii folosite
- **Backend:** Java 21+, Spring Boot 4, Spring Web, Spring Data JPA, Spring Security (JWT + BCrypt), Bean Validation
- **Frontend:** React, Vite, Tailwind CSS
- **Baza de date:** PostgreSQL 16
- **DevOps & Hosting:** Docker, Docker Compose, Render / Vercel / Neon

## Functionalitati

### Implementate
- [x] Infrastructura containerizata pentru baza de date PostgreSQL (Docker Compose)
- [x] Popularea automata a catalogului (`DataSeeder`) cu 3 categorii si 15 produse
- [x] API REST pentru catalog: listare categorii, produse evidentiate, detalii produs dupa slug
- [x] Cautare dupa nume, filtrare dupa categorie si interval de pret, sortare (noutate, pret crescator/descrescator)
- [x] Calcul automat al procentului de reducere pe baza celui mai mic pret din ultimele 30 de zile
- [x] Configurare CORS pentru integrarea cu frontend-ul React

### In dezvoltare
- [ ] Cos de cumparaturi si plasare comenzi (validare pe server, scadere automata a stocului)
- [ ] Autentificare si autorizare pe roluri (`CLIENT`, `ADMIN`) cu JWT si parole criptate cu BCrypt
- [ ] Panou de administrare (CRUD produse, gestionare status comenzi)
- [ ] Dashboard de vanzari cu statistici si grafice
- [ ] Coduri de reducere (cupoane procentuale si fixe, cu valabilitate si limita de utilizari)
- [ ] Documentatie API interactiva (OpenAPI / Swagger)
- [ ] Interfata web responsive in React (inclusiv pagini legale si banner cookies)
- [ ] Teste automate (JUnit 5 + Mockito) si containerizare completa (`docker-compose.yml`)

## Instalare si rulare locala

### Cerinte preliminare
- Java 21+ (JDK)
- Maven 3.9+
- Docker Desktop
- Node.js 20+ *(pentru frontend)*

### Pasi de pornire
1. Cloneaza repository-ul:
   ```bash
   git clone [https://github.com/Petrisor29/atelier-botanica-ecommerce.git](https://github.com/Petrisor29/atelier-botanica-ecommerce.git)
   cd atelier-botanica-ecommerce

2. Creeaza fisierul .env din template si configureaza variabilele locale:

Bash
cp .env.example .env
3. Porneste baza de date PostgreSQL cu Docker:

Bash
docker compose up -d
4. Porneste backend-ul Spring Boot (ruleaza pe portul 8081):

Bash
cd backend
mvn spring-boot:run


Endpoint-uri API disponibile
GET /api/categories - lista categoriilor

GET /api/products - lista produselor (suporta parametrii category, search, minPrice, maxPrice, sort)

GET /api/products/featured - produse evidentiate

GET /api/products/{slug} - detaliile unui produs

Conturi si date de test
Administrator: (se vor adauga dupa implementarea modulului de autentificare)

Client: (se vor adauga dupa implementarea modulului de autentificare)

Cupoane de test: (se vor adauga dupa implementarea modulului de cupoane)

Resurse si instrumente utilizate
Imagini: Fotografii cu licenta libera (Unsplash).

Asistenta dezvoltare: Gemini a fost utilizat ca asistent pentru structurarea arhitecturii, generarea de cod boilerplate si documentatie. Intregul cod a fost revizuit, inteles si testat de autor.