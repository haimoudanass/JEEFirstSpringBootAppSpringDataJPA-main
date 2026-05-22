# JEEFirstSpringBootAppSpringDataJPA-main

Application Spring Boot (Spring Data JPA) — gestion de produits avec API REST.

## Lancer le projet

```bash
./mvnw spring-boot:run
```

API : http://localhost:8085/products

Profil H2 (sans MySQL) :

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=h2
```
