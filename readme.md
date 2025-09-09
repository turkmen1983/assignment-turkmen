# Lost & Found — Technical Assessment (Java 17, Spring Boot 3, H2)

A production-style technical assessment app that:

- **Admin** uploads a PDF of *lost items* → app parses and stores them in H2.
- **Users** list items and **claim** quantities.
- **Admin** lists **claimed items** with user names retrieved from a **mock User Service** (per requirements).

---

## Tech Stack

- Java 17, Spring Boot 3.x
- Spring Web, Spring Data JPA, Bean Validation
- H2 in-memory DB
- Apache PDFBox (PDF parsing)
- springdoc-openapi (Swagger UI for easy testing)
- Lombok (annotation processing, reduces boilerplate)

---

## Getting Started

### Prerequisites
- JDK 17+
- Maven 3.9+
- IntelliJ IDEA users:
    - Install **Lombok plugin**
    - Enable **Annotation Processing** in *Settings → Build, Execution, Deployment → Compiler → Annotation Processors*

### Run locally
```bash


./mvnw spring-boot:run

```


# Access the app

- Swagger UI: http://localhost:8080/swagger-ui.html

- H2 Console: http://localhost:8080/h2-console

- JDBC URL: jdbc:h2:mem:lostfound

- User: sa

- Password: (leave blank)

# 🔄 Example Workflow (via Swagger UI)

## Create a lost item

- POST /api/items
Content-Type: application/json
```
{
  "itemName": "Laptop",
  "place": "Airport",
  "quantity": 2
}
```
List all lost items

GET /api/items
Claim an item

POST /api/claims
Content-Type: application/json
```
{
  "itemId": 1,
  "userId": 1,
  "quantity": 1
}
```
Get claims for a user

GET /api/claims/user/1
Admin view (with mock user names)

GET /api/admin/claims
Bulk upload via PDF

POST /api/items/upload
Content-Type: multipart/form-data
file=@lostitems.pdf
Supported formats in the PDF:

CSV style:
```
ItemName,Place,Quantity
Phone,Library,2
Block style:

ItemName: Headphones
Quantity: 2
Place: Railway Station

```
🧪 Tests

Run the test suite:
```
./mvnw test
```
# Included tests

## LostFoundIntegrationTest
End-to-end flow with MockMvc, including:

Create item → Claim → Admin listing

Upload PDF (block format) → Items listed

## ClaimServiceTest
Unit tests for claim service:

Happy path claim

Over-claim (error case)

### Notes: Tests generate an in-memory PDF with PDFBox to simulate file upload. H2 runs in-memory, so tests are isolated.

# ⚙️ Configuration

src/main/resources/application.yml key points:

H2 in-memory DB (jdbc:h2:mem:lostfound)

Schema auto-create (spring.jpa.hibernate.ddl-auto: update)

OpenAPI docs at /swagger-ui.html

H2 Console at /h2-console

spring.jpa.open-in-view: false (we use fetch-join queries to avoid lazy initialization issues)

(Optional) To silence PDFBox font warnings:

logging:
  level:
    org.apache.pdfbox: error
# 🧩 Known Constraints

PDF must be text-based (selectable text). Image scans won’t work (no OCR).

User names come from a mock UserService in-memory map (per assignment requirements).

No authentication or authorization (single profile only).

Items/claims are not persisted across restarts (H2 in-memory).

# 💡 Possible Improvements

OCR for scanned PDFs using Tesseract (tess4j).

Stronger validation during upload (skip or report invalid lines).

Idempotent uploads (hash rows to avoid duplicates).

Pagination & filtering for /api/items (e.g., by name/place).

Optimistic locking on LostItem for safe concurrent claims.

Role-based security with Spring Security (USER vs ADMIN).

Externalized user service (Feign/WebClient) to simulate microservice integration.

Flyway/Liquibase migrations (if DB persistence is added).

Dockerfile to run as a container.

Project Structure

com.assignment.turkmen
 ├─ controller/        # REST controllers
 ├─ dto/               # API DTOs
 ├─ entity/            # JPA entities (with BaseEntity timestamps)
 ├─ repository/        # Spring Data repositories
 ├─ service/           # Services (LostItem, Claim, Admin, mock UserService)
 └─ util/              # PdfParserUtil for parsing uploaded PDFs
Deliverables Checklist

 Code hosted in Git repo

 README with setup instructions

 Documentation inline in code

 Tests included and passing

 Admin + User flows working via Swagger