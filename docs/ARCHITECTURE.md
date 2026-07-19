# Architecture

## Overview

The system is split into two independently runnable Spring Boot services
that share the same overall domain (health insurance) but different
responsibilities:

```
                        ┌─────────────────────┐
                        │        User          │
                        │ (browser, Thymeleaf) │
                        └──────────┬───────────┘
                                   │
             ┌─────────────────────┴─────────────────────┐
             ▼                                             ▼
  ┌───────────────────────┐                    ┌───────────────────────────┐
  │   insurance-portal      │                    │    insurance-service       │
  │   (port 8080)           │                    │    (port 7777)             │
  │                         │                    │                            │
  │ - Policy holder signup  │                    │ - Hospital / doctor portal │
  │ - Admin console          │                    │ - Appointments & checkups  │
  │ - Hospital registration  │                    │ - Ambulance dispatch       │
  │ - Insurance claims       │                    │ - Laboratory workflow      │
  │                         │                    │ - Pharmacy workflow        │
  │                         │                    │ - PDF patient reports      │
  └───────────┬─────────────┘                    └─────────────┬──────────────┘
              │ JDBC (MySQL)                                     │ JDBC (MySQL)
              ▼                                                  ▼
     `insuranceservice` DB                                `healthservice` DB
```

The two services are **not** currently networked to each other (no shared
REST calls) — they are deployed side by side against separate MySQL schemas.
This mirrors how the original project was structured; unifying them behind a
single gateway/API is listed under [Future Improvements](../README.md#future-improvements).

## insurance-portal

- **Stack**: Spring Boot 2.7, Spring Security, Spring Data JPA, Thymeleaf,
  Bootstrap.
- **Security**: Three separate `SecurityFilterChain` configs
  (`AdminSecurityConfig`, `HospitalSecurityConfig`, plus the default policy
  holder chain), each with its own `UserDetailsService`, so admins,
  hospitals, and policy holders authenticate against different tables with
  role-based access.
- **Core domain objects**: `Policy`, `Hospital`, `Admin`, `ClaimData`,
  `MyData` (policy holder profile).

## insurance-service

- **Stack**: Spring Boot 2.7, Spring Security, Spring Data JPA, Thymeleaf,
  a PDF generation utility (`PdfGenerator`).
- **Security**: Four role-specific filter chains — admin, doctor, lab, and
  pharmacy — each backed by its own `UserDetailsService`.
- **Core domain objects**: `Doctor`, `Appointment`, `Patientcheckup`,
  `Discharge`, `Driver` / `Patientambulance`, `Laboratory` / `Patientlab`,
  `Pharmacy` / `Patientpharmeasy`, `Payment`, `PdfUpload`.
- **PDF reports**: generated patient reports are written to a configurable
  local directory (`PDF_OUTPUT_DIR`, see `.env.example`) rather than a
  hardcoded path.

## Data flow (typical claim)

1. A policy holder registers and buys a policy in **insurance-portal**.
2. They visit a hospital, which is onboarded in **insurance-service**
   (doctor/appointment/checkup flow).
3. The hospital or patient files a claim back in **insurance-portal**
   (`ClaimData`), which an admin approves or rejects.
4. Related services — lab tests, pharmacy orders, ambulance requests, and the
   patient's PDF report — are all handled within **insurance-service**.
