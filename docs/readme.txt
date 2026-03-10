Project: cafeteria-ordering-system
File: /home/software/SWE_COURSE/proj_code/readme.txt

Goal:
- Spring Boot / Spring MVC backend that serves:
    - Server-rendered HTML (Thymeleaf) for legacy web UI
    - REST API (/api/v1/**) for future SPA / mobile clients (React Native, Vue)
- Modular multi-module layout so frontends can be replaced independently
- Clear separation of web MVC controllers (HTML) and REST controllers (JSON)

Recommended stack:
- Spring Boot, Spring MVC, Spring Data JPA, Spring Security (JWT/OAuth2)
- PostgreSQL, Flyway for migrations
- Maven (or Gradle) multi-module build
- Docker for local dev / infra
- OpenAPI (Swagger) for API docs
- CI (GitHub Actions)

Top-level layout (multi-module):
- cafeteria-ordering-system/
    - pom.xml (parent) or build.gradle (parent)
    - README.md
    - docs/
    - infra/
        - docker-compose.yml
        - Dockerfile
        - k8s/ (optional)
    - modules/
        - backend/
            - pom.xml
            - src/main/java/com/yourorg/cafeteria/
                - CafeteriaApplication.java
                - config/
                    - WebMvcConfig.java        # view resolvers, static resources
                    - ApiConfig.java           # CORS, message converters
                    - SecurityConfig.java
                - controller/
                    - mvc/                     # controllers returning views (Thymeleaf)
                        - HomeController.java
                        - OrderMvcController.java
                    - api/                     # JSON REST controllers for mobile/SPAs
                        - AuthRestController.java
                        - OrderRestController.java
                        - MenuRestController.java
                - service/
                    - OrderService.java
                    - MenuService.java
                    - UserService.java
                - dto/                       # API DTOs (request/response)
                - model/                     # JPA entities
                - repository/                # Spring Data JPA repositories
                - mapper/                    # MapStruct or manual mappers (entity <-> dto)
                - exception/                 # centralized error handling (ControllerAdvice)
            - src/main/resources/
                - application.yml
                - db/migration/              # Flyway migration scripts
            - src/test/
        - common/                       # shared code: DTOs, validation, constants, openapi models
            - pom.xml
            - src/main/java/com/yourorg/cafeteria/common/
        - data/                         # JPA entities + repositories (if prefer separate)
            - pom.xml
        - auth/                         # auth module (JWT helpers, token service)
            - pom.xml
        - web-client/                    # placeholder for future Vue.js SPA
            - package.json
            - src/
        - mobile-client/                 # placeholder for future React Native app
            - package.json
            - src/
        - integration-tests/             # end-to-end tests using Testcontainers
    - scripts/
        - build.sh
        - run-dev.sh

Package naming convention:
- com.yourorg.cafeteria.<module> (replace yourorg)

API design conventions:
- Base path: /api/v1/
- REST controllers produce/consume application/json
- MVC controllers map to /app/** or root for HTML pages
- Authentication:
    - /api/v1/auth/login (returns JWT)
    - /api/v1/auth/refresh
- Example resource endpoints:
    - GET /api/v1/menus
    - GET /api/v1/orders
    - POST /api/v1/orders
    - GET /api/v1/orders/{id}
    - POST /api/v1/payments

Frontend integration notes:
- Keep DTOs in common/ module to reuse contract between backend and frontend (or publish OpenAPI)
- Enable CORS and token-based auth for API access from SPAs/mobile
- Serve static assets (legacy HTML) from backend under /app; move to dedicated CDN/static hosting when SPA is adopted
- Maintain API versioning to support both legacy views and new clients during migration

Database & migrations:
- Use Flyway under src/main/resources/db/migration
- Keep entities and migration scripts synchronized
- Use Testcontainers for CI integration tests

CI/CD & infra:
- Provide Dockerfile for backend and docker-compose with PostgreSQL
- Add GitHub Actions workflows:
    - build/test
    - build + push Docker image
    - deploy to staging

Testing:
- Unit tests: junit/jupiter + mockito
- Integration tests: SpringBootTest + Testcontainers (postgres)
- Contract tests: Spring Cloud Contract or Postman/Newman for API

Useful files to add now:
- modules/backend/src/main/resources/application.yml (profiles: dev/test/prod)
- modules/backend/src/main/java/.../config/ApiConfig.java (CORS & JSON settings)
- modules/backend/src/main/java/.../controller/api/OrderRestController.java (skeleton)
- openapi.yml generated from controllers

Quick migration path to SPA/mobile:
1. Implement full JSON-based API endpoints alongside MVC views.
2. Publish OpenAPI schema.
3. Create Vue/React Native clients against API; serve SPA as static when ready.
4. Gradually retire Thymeleaf controllers and view assets.

End.