cafeteria-ordering-system/
├── pom.xml                          # Parent POM
├── README.md
│
├── modules/
│   ├── domain/
│   │   ├── pom.xml
│   │   └── src/main/java/com/yourorg/cafeteria/domain/
│   │       ├── entity/              # JPA entities
│   │       │   ├── Order.java
│   │       │   ├── MenuItem.java
│   │       │   └── User.java
│   │       ├── repository/          # Spring Data JPA repositories
│   │       │   ├── OrderRepository.java
│   │       │   ├── MenuItemRepository.java
│   │       │   └── UserRepository.java
│   │       ├── service/             # Business logic layer
│   │       │   ├── OrderService.java
│   │       │   ├── MenuService.java
│   │       │   └── UserService.java
│   │       └── exception/           # Domain exceptions
│   │           └── DomainException.java
│   │
│   ├── web-mvc/
│   │   ├── pom.xml
│   │   ├── src/main/java/com/yourorg/cafeteria/web/
│   │   │   ├── CafeteriaApplication.java
│   │   │   ├── config/
│   │   │   │   ├── WebMvcConfig.java
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── OrderController.java
│   │   │   │   └── MenuController.java
│   │   │   └── exception/
│   │   │       └── GlobalExceptionHandler.java
│   │   └── src/main/resources/
│   │       ├── application.yml
│   │       ├── templates/           # Thymeleaf templates
│   │       │   ├── home.html
│   │       │   ├── order.html
│   │       │   └── menu.html
│   │       └── static/              # CSS, JS, images
│   │           ├── css/
│   │           └── js/
│
└── infra/
    └── docker-compose.yml