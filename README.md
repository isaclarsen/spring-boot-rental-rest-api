[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/kj18yhFk)

# REST API för Fulköpings Uthyrning AB

Detta projekt är ett fullt fungerande och säkert REST API byggt med Java och Spring Boot. API:et fungerar som backend-system för ett uthyrningsföretag och hanterar kunder, uthyrningsbara föremål och bokningar.

Projektet är utvecklat som en del av inlämningsuppgiften i kursen och demonstrerar principer för modern API-utveckling, inklusive en lagerindelad arkitektur, säkerhet, validering och robust felhantering.

## Funktioner

* **Fullständig CRUD-hantering:** Skapa, läs, uppdatera och radera (CRUD) för alla huvudresurser:
    * `Items` (Föremål)
    * `Users` (Kunder/Användare)
    * `Rentals` (Uthyrningar)
* **Säker API-åtkomst:** Alla endpoints (förutom dokumentationen) är skyddade och kräver en giltig API-nyckel.
* **Logik mot dubbelbokning:** Ett robust system som förhindrar att ett föremål bokas av flera personer under samma tidsperiod.
* **Validering:** All inkommande data valideras för att säkerställa dataintegritet.
* **Centraliserad felhantering:** Konsekventa och informativa felsvar för en bra utvecklarupplevelse.
* **Interaktiv API-dokumentation:** Genererad med Springdoc OpenAPI (Swagger) för enkel testning och utforskning av API:et.

## Teknisk Specifikation

* **Java 17+**
* **Spring Boot 3+**
* **Spring Security:** För hantering av API-nyckelautentisering.
* **Spring Data JPA / Hibernate:** För kommunikation med databasen.
* **H2 Database:** In-memory-databas för enkel testning och körning.
* **Maven:** För projekthantering och byggen.
* **SLF4J:** För strukturerad loggning.
* **Springdoc OpenAPI (Swagger):** För API-dokumentation.

### Förutsättningar

* **Java Development Kit (JDK) 17** eller senare.
* **Apache Maven**.
* **Git**.

## Användning av API:et

### Autentisering

Alla anrop till API:et (förutom till `/swagger-ui/**` och `/v3/api-docs/**`) måste innehålla en giltig API-nyckel i HTTP-headern.

* **Header-namn:** `API_KEY`
* **Värde:** `4u1k0p1n9` (standardvärdet i koden, använd denna API-nyckel när du ska testa)

**Exempel med `curl`:**
```bash
curl -X GET "http://localhost:8080/api/item/1" \
-H "API_KEY: 4u1k0p1n9"
```
Om en ogiltig eller saknad nyckel används, returnerar API:et statuskod `401 Unauthorized`.

### Endpoints
En fullständig lista och möjlighet att testa alla endpoints finns i Swagger-dokumentationen. De tre huvudresurserna är:
* `/api/item`
* `/api/user`
* `/api/rental`

## Uppfyllnad av VG-krav

Här beskrivs hur projektet uppfyller kraven för betyget Väl Godkänt.

#### 1. Säkerställa unik uthyrning och bevara historik

* **Förhindra dubbelbokning:** Löst genom en anpassad databasfråga i `RentalRepository`: `findByItemIdAndEndDateAfterAndStartDateBefore(...)`. Denna metod anropas i `RentalService` varje gång en ny uthyrning skapas och säkerställer att inga tidsmässigt överlappande bokningar kan existera för samma föremål.
* **Uthyrningshistorik:** Varje slutförd uthyrning sparas som en `Rental`-entitet i databasen och raderas inte. Detta skapar en komplett och spårbar historik över vem som har hyrt vad och när, vilket är viktigt vid t.ex. skadeärenden.

#### 2. Implementera enkel autentisering

* Projektet använder **Spring Security** för att implementera en robust autentisering med API-nyckel.
* Ett anpassat **`AuthenticationFilter`** fångar upp varje inkommande anrop.
* Filtret extraherar `API_KEY` från headern och validerar den i en `AuthenticationService`.
* Swagger-dokumentationen är "vitlistad" i `SecurityConfig` så att den förblir tillgänglig utan API-nyckel, vilket är praxis för att göra dokumentationen lättillgänglig.

#### 3. Hantera parallella bokningar

* Detta krav är synonymt med att förhindra dubbelbokningar och är löst med samma mekanism som beskrivs i punkt 1. Den datumbaserade kontrollen är atomär inom en transaktion, vilket gör den säker även vid parallella anrop.

#### 4. Använda ett tredjepartsbibliotek

* Projektet använder **SLF4J (Simple Logging Facade for Java)** genomgående för strukturerad och konfigurerbar loggning, vilket är standard inom professionell Java-utveckling.

#### 5. Återanvänd kod med komponenter och abstraktioner

* **Data Transfer Objects (DTOs):** Projektet använder DTOs (`CreateRentalRequestDTO`, `RentalResponseDTO`, etc.) för att separera den interna databasmodellen från det publika API:et. Detta ökar säkerheten, flexibiliteten och gör API-kontraktet tydligt.
* **Mapper-mönstret:** För att konvertera mellan entiteter och DTOs används en dedikerad `RentalDTOMapper`. Denna mapper implementerar Javas funktionella `Function`-gränssnitt, vilket är ett modernt och högst återanvändbart designmönster som fungerar utmärkt med Javas Stream API.

#### 6. Användning av en Postman-samling för testning

* En Postman-samling (`Fulköping_API.postman_collection.json`) finns i projektets rotmapp, skickar även med i inlämningen. Den innehåller alla 15 endpoints, färdiga att importeras och användas för att testa API:et.
* Samlingen är konfigurerad att automatiskt skicka med API-nyckeln för alla anrop.

---