# Pastebin Lite

## Description
A small Pastebin-like web application. Users can create text pastes, get shareable URLs, and view them. Supports TTL and max views.

## How to Run Locally
1. Clone repo: `git clone https://github.com/YOUR_USERNAME/pastebin-lite.git`
2. Create MySQL database: `pastebin_lite`
3. Update `application.properties` with DB credentials
4. Run `PastebinLiteApplication.java` in IntelliJ
5. Open endpoints:
    - Health: GET `/api/healthz`
    - Create paste: POST `/api/pastes`
    - Fetch paste: GET `/api/pastes/{id}`
    - View paste: GET `/p/{id}`

## Persistence Layer
- MySQL
- Spring Data JPA
- `ddl-auto=update` to auto-create tables

## Design Decisions
- DTOs separate from Entity
- `PasteResponse` for GET API response
- `CreatePasteRequest` & `CreatePasteResponse` for POST
- Global exception handling for 404 & 400
- Thymeleaf for HTML rendering
- Views increment counted in service layer
