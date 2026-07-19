# Folder Structure

```
health-insurance-management-system/
├── insurance-portal/              # Policy holder / admin / hospital portal (Spring Boot, port 8080)
│   ├── src/main/java/com/example/insurance/
│   │   ├── controller/            # HTTP endpoints
│   │   ├── service/                # Business logic
│   │   ├── model/                  # JPA entities (Policy, Hospital, Admin, ClaimData, MyData)
│   │   ├── Repository/             # Spring Data repositories
│   │   ├── insuranceadmin/         # Admin auth (UserDetails, SecurityConfig)
│   │   ├── hospital/                # Hospital auth (UserDetails, SecurityConfig)
│   │   ├── security/                 # Role / Authority / UserRole enums
│   │   └── utility/                  # Shared helpers
│   ├── src/main/resources/
│   │   ├── templates/               # Thymeleaf views
│   │   ├── static/                   # CSS/JS/images (Bootstrap-based theme)
│   │   └── application.properties    # Env-var driven config
│   ├── .env.example
│   └── pom.xml
│
├── insurance-service/              # Hospital-side services (Spring Boot, port 7777)
│   ├── src/main/java/com/exam/InsuranceService/
│   │   ├── controller/              # HTTP endpoints (file upload, hospital, shortlist, etc.)
│   │   ├── service/                  # Business logic
│   │   ├── model/                    # JPA entities (Doctor, Appointment, Patientlab, ...)
│   │   ├── repository/               # Spring Data repositories
│   │   ├── admin/ doctor/ lab/ pharmacy/  # Per-role auth configs
│   │   ├── security/                  # Role / Authority / UserRole enums
│   │   └── utility/                    # PdfGenerator, SecurityUtility
│   ├── src/main/resources/
│   │   ├── templates/                 # Thymeleaf views (grouped by role: admin/, doctor/, lab/, pharmacy/)
│   │   ├── static/                     # CSS/JS/images
│   │   └── application.properties      # Env-var driven config
│   ├── .env.example
│   └── pom.xml
│
├── screenshots/                    # Product screenshots referenced from the README
├── docs/                           # Architecture, setup, and deployment docs (this folder)
├── .github/                        # CI workflow + issue/PR templates
├── LICENSE, README.md, CONTRIBUTING.md, CODE_OF_CONDUCT.md, SECURITY.md, CHANGELOG.md
└── .gitignore, .editorconfig
```

## Naming note

The two modules use different base packages (`com.example.insurance` vs
`com.exam.InsuranceService`) because they started as separate projects. This
is preserved as-is to avoid a large, risky rename across every file; see
[Future Improvements](../README.md#future-improvements) for unifying them.
