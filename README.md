<p align="center">
  <img src="assets/banner.svg" alt="Health Insurance Management System banner" width="100%"/>
</p>

<h1 align="center">Health Insurance Management System</h1>

<p align="center">
  A two-service Spring Boot platform for managing health insurance policies, claims,
  hospitals, appointments, labs, pharmacies, and ambulance dispatch — with dedicated,
  role-based logins for every actor in the workflow.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-11-orange?logo=openjdk&logoColor=white" alt="Java 11"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-2.7-brightgreen?logo=springboot&logoColor=white" alt="Spring Boot 2.7"/>
  <img src="https://img.shields.io/badge/Spring%20Security-RBAC-6DB33F?logo=springsecurity&logoColor=white" alt="Spring Security"/>
  <img src="https://img.shields.io/badge/Thymeleaf-3-005F0F?logo=thymeleaf&logoColor=white" alt="Thymeleaf"/>
  <img src="https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white" alt="MySQL 8"/>
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven"/>
  <br/>
  <img src="https://github.com/%3Cusername%3E/%3Crepository%3E/actions/workflows/ci.yml/badge.svg" alt="CI status"/>
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="MIT License"/>
  <img src="https://img.shields.io/badge/PRs-welcome-brightgreen.svg" alt="PRs welcome"/>
  <img src="https://img.shields.io/badge/Maintained-yes-success.svg" alt="Maintained"/>
</p>

<p align="center">
  <a href="#-features">Features</a> •
  <a href="#-architecture">Architecture</a> •
  <a href="#-screenshots">Screenshots</a> •
  <a href="#-getting-started">Getting Started</a> •
  <a href="#-configuration">Configuration</a> •
  <a href="#-roadmap">Roadmap</a> •
  <a href="#-contributing">Contributing</a>
</p>

---

> **Replace `<username>/<repository>`** in the CI badge above with your
> actual GitHub path once pushed, so it links to your real Actions run.

## 📖 Overview

This repository models a real-world health insurance workflow as **two
independently deployable Spring Boot services**:

- **`insurance-portal`** (port `8080`) — the customer-facing side: policy
  holder registration, browsing/purchasing policies, filing claims, hospital
  registration, and an admin console for reviewing claims.
- **`insurance-service`** (port `7777`) — the provider-facing side: doctor
  and appointment management, patient checkups and discharge, lab and
  pharmacy order workflows, ambulance dispatch, and PDF patient report
  generation.

Both services are built with Spring Boot, Spring Security (separate
authentication chains per role), Spring Data JPA against MySQL, and
server-rendered Thymeleaf views styled with Bootstrap.

## ✨ Features

- 🔐 **Role-based authentication** — independent Spring Security filter
  chains for policy holders, admins, hospitals, doctors, labs, and
  pharmacies, each with their own `UserDetailsService`.
- 📋 **Policy & claims management** — browse and purchase policies, file
  claims, admin approval workflow.
- 🏥 **Hospital & doctor workflow** — hospital onboarding, doctor
  registration, appointment booking, patient checkups and discharge.
- 🧪 **Lab module** — patients routed to lab tests tied to their visit.
- 💊 **Pharmacy module** — medication orders tied to a patient visit.
- 🚑 **Ambulance dispatch** — driver registration and patient ambulance
  requests.
- 🧾 **PDF patient reports** — generated with iText and written to a
  configurable output directory.
- ⚙️ **Environment-based configuration** — zero secrets committed; every
  module ships a `.env.example`.
- ✅ **CI on every push** — both modules build and boot their full Spring
  context against a real MySQL service container in GitHub Actions.

## 🏗 Architecture

```mermaid
flowchart LR
    U[👤 User / Browser] --> P[insurance-portal :8080]
    U --> S[insurance-service :7777]

    subgraph P[insurance-portal :8080]
        P1[Policy holder signup & login]
        P2[Browse / purchase policies]
        P3[File & track claims]
        P4[Admin claim review]
        P5[Hospital registration]
    end

    subgraph S[insurance-service :7777]
        S1[Doctor & appointment mgmt]
        S2[Patient checkup / discharge]
        S3[Lab workflow]
        S4[Pharmacy workflow]
        S5[Ambulance dispatch]
        S6[PDF report generation]
    end

    P -- JDBC --> DB1[(insuranceservice)]
    S -- JDBC --> DB2[(healthservice)]
```

The two services are **not** networked to each other today — they run side
by side against separate MySQL schemas, which mirrors the original project
structure. Unifying them behind a shared API is tracked in the
[Roadmap](#-roadmap).

📄 Full write-up, including the claim lifecycle data flow, in
[`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md).

## 📁 Folder Structure

```
health-insurance-management-system/
├── insurance-portal/       # Policy holder / admin / hospital portal (port 8080)
├── insurance-service/      # Doctor / lab / pharmacy / ambulance services (port 7777)
├── assets/                 # README banner and static brand assets
├── screenshots/            # UI screenshots used in the gallery below
├── docs/                   # Architecture, dev, deployment & user guides
├── .github/                # CI workflow, issue & PR templates
├── README.md, LICENSE, CONTRIBUTING.md, CODE_OF_CONDUCT.md, SECURITY.md, CHANGELOG.md
└── .gitignore, .editorconfig
```

Full annotated tree (down to the Java package level) in
[`docs/FOLDER_STRUCTURE.md`](docs/FOLDER_STRUCTURE.md).

## 🖼 Screenshots

<details open>
<summary><strong>insurance-portal</strong> — policy holder, admin & hospital</summary>
<br/>

| Home | About | Our Services |
|---|---|---|
| ![Home](screenshots/insure-home.PNG) | ![About](screenshots/insure-about.PNG) | ![Services](screenshots/insure-our-service.PNG) |

| Policy Holder Sign In | Policy Holder Sign Up | Contact |
|---|---|---|
| ![Sign in](screenshots/insure-signin.PNG) | ![Sign up](screenshots/insure-signup.PNG) | ![Contact](screenshots/insure-contact.PNG) |

| Admin Sign In | Admin Sign Up | Hospital Admin Sign In |
|---|---|---|
| ![Admin sign in](screenshots/insure-admin-signin.PNG) | ![Admin sign up](screenshots/insure-admin-signup.PNG) | ![Hospital admin](screenshots/hospital-admin-signin.PNG) |

| Insurance Claim | Claim Result | Hospital |
|---|---|---|
| ![Claim](screenshots/insurance-claim.PNG) | ![Claimed](screenshots/insurance-claimed.PNG) | ![Hospital](screenshots/hospital.PNG) |

</details>

<details>
<summary><strong>insurance-service</strong> — doctor, lab, pharmacy & ambulance</summary>
<br/>

| Doctor Sign In | Doctor Sign Up | Book Appointment |
|---|---|---|
| ![Doctor sign in](screenshots/doctor-signin.PNG) | ![Doctor sign up](screenshots/doctor-signup.PNG) | ![Book appointment](screenshots/book-appointment.PNG) |

| Hospital Treatment | Patient Details | Patient Details (cont.) |
|---|---|---|
| ![Treatment](screenshots/hospital-treatment.PNG) | ![Patient 1](screenshots/patient-details-01.PNG) | ![Patient 2](screenshots/patient-details-02.PNG) |

| Laboratory Sign In | Laboratory Sign Up | Ambulance Service |
|---|---|---|
| ![Lab sign in](screenshots/laboratory-signin.PNG) | ![Lab sign up](screenshots/laboratory-signup.PNG) | ![Ambulance](screenshots/ambulance-service.PNG) |

| Ambulance Driver Sign In | Pharmacy Sign In | Pharmacy Sign Up |
|---|---|---|
| ![Driver sign in](screenshots/ambulance-driver-signin.PNG) | ![Pharmacy sign in](screenshots/pharmacy-signin.PNG) | ![Pharmacy sign up](screenshots/pharmacy-signup.PNG) |

| Micro-Hospital Home | Micro-Hospital About | |
|---|---|---|
| ![Micro home](screenshots/micro-hospital-home.PNG) | ![Micro about](screenshots/micro-hospital-about.PNG) | |

</details>

## 🎬 Demo Video

> 🚧 **Coming soon.** A walkthrough video covering the full policy → claim →
> hospital → discharge flow will be linked here.

## 🌐 Live Demo

> 🚧 **Coming soon.** This project isn't deployed yet — see
> [`docs/DEPLOYMENT_GUIDE.md`](docs/DEPLOYMENT_GUIDE.md) if you'd like to
> deploy your own instance in the meantime.

## 🚀 Getting Started

### Prerequisites
- Java 11
- MySQL 8 running locally (or via Docker)
- No local Maven install needed — both modules bundle the `./mvnw` wrapper

### Quick start

```bash
git clone https://github.com/<username>/health-insurance-management-system.git
cd health-insurance-management-system

# 1. Create the two databases (insuranceservice, healthservice)
#    — see docs/DEVELOPMENT_GUIDE.md

# 2. Configure environment variables for each module
cp insurance-portal/.env.example insurance-portal/.env
cp insurance-service/.env.example insurance-service/.env
# edit both .env files with real DB / mail credentials

# 3. Run both services (separate terminals)
cd insurance-portal && ./mvnw spring-boot:run   # http://localhost:8080
cd insurance-service && ./mvnw spring-boot:run  # http://localhost:7777
```

Full setup walkthrough in [`docs/DEVELOPMENT_GUIDE.md`](docs/DEVELOPMENT_GUIDE.md).

## ⚙️ Configuration

Every configurable value is an environment variable with a safe local
default — nothing is hardcoded, nothing is committed. Set these via each
module's `.env` (copied from `.env.example`):

| Variable | Used by | Default | Purpose |
|---|---|---|---|
| `DB_HOST` / `DB_PORT` / `DB_NAME` | both | `localhost` / `3306` / module-specific | MySQL connection |
| `DB_USERNAME` / `DB_PASSWORD` | both | `root` / `root` | MySQL credentials |
| `SERVER_PORT` | both | `8080` / `7777` | HTTP port |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | both | *(empty)* | Gmail SMTP for outgoing mail — use a Gmail [App Password](https://myaccount.google.com/apppasswords), never your real password |
| `APP_SECURITY_USERNAME` / `APP_SECURITY_PASSWORD` | both | `admin` / `changeme` | Default Spring Security basic-auth user |
| `PDF_OUTPUT_DIR` | insurance-service | `./reports` | Where generated patient-report PDFs are written |
| `PDF_LOGO_PATH` | insurance-service | `./src/main/resources/static/img/logo.png` | Clinic logo used on generated PDFs |

See [`docs/DEVELOPMENT_GUIDE.md`](docs/DEVELOPMENT_GUIDE.md) for how to load
a `.env` file into Spring Boot (it isn't read natively).

## 📘 Usage

Register through the sign-up flow for whichever role you want to test —
there's no pre-seeded data. [`docs/USER_GUIDE.md`](docs/USER_GUIDE.md) walks
through the full lifecycle: policy holder → hospital → doctor → lab/pharmacy
→ claim.

## 🚢 Deployment

Building production JARs, environment setup, an example `Dockerfile`, and
persistent-storage notes for PDF reports/uploads are all in
[`docs/DEPLOYMENT_GUIDE.md`](docs/DEPLOYMENT_GUIDE.md).

## 🗺 Roadmap

- [x] Externalize all secrets to environment variables
- [x] CI pipeline with a real MySQL service container (no more "skip tests to go green")
- [ ] Docker Compose file to bring up both services + MySQL with one command
- [ ] Integration tests around the claims-approval and appointment flows
- [ ] OpenAPI/Swagger docs once a REST API layer exists
- [ ] Deploy a public live demo

## 🔭 Future Enhancements

- Unify the two services behind a single API gateway / consistent base
  package naming (`com.example.insurance` vs `com.exam.InsuranceService` today).
- Move file/PDF storage from local disk to object storage (S3-compatible)
  for multi-instance deployments.
- Replace per-role hardcoded Thymeleaf template folders with a shared
  component library.
- Add pagination and search to admin/hospital list views.

## 🤝 Contributing

Contributions are welcome! See [`CONTRIBUTING.md`](CONTRIBUTING.md) for the
workflow, coding conventions, and PR checklist. Please also read the
[Code of Conduct](CODE_OF_CONDUCT.md).

## 🔒 Security

Found a vulnerability? Please **do not** open a public issue — see
[`SECURITY.md`](SECURITY.md) for responsible disclosure. Publishing a fork
of this repo? Read [`docs/GIT_HISTORY_CLEANUP.md`](docs/GIT_HISTORY_CLEANUP.md)
first.

## 📄 License

Distributed under the MIT License. See [`LICENSE`](LICENSE) for details.

## 👤 Author

Maintained by the project author — update this section with your name,
GitHub profile, and LinkedIn/contact link before publishing.

## 🙏 Acknowledgements

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Thymeleaf](https://www.thymeleaf.org/)
- [iText PDF](https://itextpdf.com/)
- [Bootstrap](https://getbootstrap.com/)
- Originally built as an academic project modeling a real-world health
  insurance workflow.
