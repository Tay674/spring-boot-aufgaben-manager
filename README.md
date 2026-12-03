# Spring Boot Aufgaben-Manager

![Java CI mit Maven](https://github.com)
![Java](https://shields.io)
![Spring Boot](https://shields.io)

Eine moderne, mehrbenutzerfähige Fullstack-Webanwendung zur Verwaltung persönlicher Aufgaben und Kategorien – entwickelt mit **Java 21**, **Spring Boot 4**, **Spring Security**, **Spring Data JPA** und einer interaktiven **REST-API mit OpenAPI/Swagger**.

---

## Features

* **Benutzerverwaltung & Sicherheit:** Selbstregistrierung (`/register.html`), Login (`/login`), Passwort-Hashing mit **BCrypt** sowie strikte **Mandantentrennung** (jeder Benutzer sieht und bearbeitet ausschließlich seine eigenen Aufgaben).
* **Aufgaben- & Kategorienverwaltung:** Erstellen, Bearbeiten, Abhaken und Löschen von Aufgaben mit Zuordnung zu Kategorien.
* **Prioritäten & Fälligkeitsdaten:** Aufgaben lassen sich nach Priorität (`NIEDRIG`, `MITTEL`, `HOCH`) einstufen und mit einem Fälligkeitsdatum (`LocalDate`) versehen – inklusive Validierung gegen vergangene Daten und optischer Warnung bei überfälligen Aufgaben.
* **Dynamische Suche & Pagination:** Kombinierte Filterung nach Titel (Case-Insensitive), Status (`erledigt`) und Priorität sowie serverseitige Blätterfunktion (`Pageable` / `VIA_DTO`).
* **Interaktive API-Dokumentation:** Vollständige OpenAPI-3-Spezifikation über **Swagger UI**.
* **Qualitätssicherung & CI:** 20 automatisierte Tests über Service-, Web- (`@WebMvcTest`) und Datenbank-Ebene (`@DataJpaTest`) sowie automatisierte **GitHub Actions CI-Pipeline**.

---

## Tech-Stack

| Bereich | Technologien |
| :--- | :--- |
| **Backend** | Java 21, Spring Boot 4.1.2, Spring Web MVC, Spring Data JPA, Bean Validation |
| **Sicherheit** | Spring Security (Form-Login, BCryptPasswordEncoder, Custom UserDetailsService) |
| **Datenbank** | PostgreSQL 16 (via Docker Compose) & H2 Database (lokale Entwicklung & Tests) |
| **Frontend** | HTML5, CSS3, Vanilla JavaScript (Fetch API) |
| **Dokumentation** | Springdoc OpenAPI / Swagger UI |
| **Testing & CI** | JUnit 5, Mockito, MockMvc, GitHub Actions |

---

## Architektur

Das Projekt folgt einer klassischen **Schichtenarchitektur (Layered Architecture)** mit strikter Trennung von Datenbank-Entities und API-DTOs (Java Records):

```text
com.example.demo
├── config       # SecurityConfig, OpenApiConfig, WebConfig (VIA_DTO)
├── controller   # REST-Endpunkte (AufgabenController, AuthController, KategorieController)
├── dto          # Request- & Response-Records inkl. Bean Validation
├── exception    # GlobalExceptionHandler (@RestControllerAdvice)
├── model        # JPA-Entities (Aufgabe, Benutzer, Kategorie) & Enums (Prioritaet)
├── repository   # Spring Data JPA Repositories & JPQL-Queries
└── service      # Fachlogik, Mandantenprüfung & Passwort-Hashing
```

---

## Lokale Installation & Start

### Voraussetzungen
* **Java 21** (JDK)
* **Git**

### Projekt starten

**Variante A: Lokal mit Maven (H2-Datenbank)**
```bash
git clone https://github.com
cd spring-boot-aufgaben-manager
./mvnw spring-boot:run
```
*(Unter Windows alternativ `mvnw.cmd spring-boot:run` oder direkt über `Projekt1Application.java` in Eclipse starten).*

**Variante B: Produktiv-Setup mit Docker & PostgreSQL**
```bash
docker compose up --build
```

*(Unter Windows alternativ `mvnw.cmd spring-boot:run` oder direkt über `Projekt1Application.java` in Eclipse starten).*

### Wichtige URLs nach dem Start
* **Web-Oberfläche (Aufgaben-Manager):** `http://localhost:8080`
* **Registrierung:** `http://localhost:8080/register.html`
* **Swagger UI (API-Dokumentation):** `http://localhost:8080/swagger-ui.html`
* **H2 Datenbank-Konsole:** `http://localhost:8080/h2-console` *(JDBC-URL: `jdbc:h2:file:./data/aufgabendb`, User: `sa`, Passwort: leer)*

---

## Tests ausführen

```bash
./mvnw test
```
