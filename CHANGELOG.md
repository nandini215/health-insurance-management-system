# Changelog

All notable changes to this project are documented here.
This project follows [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

## [Unreleased]

### Fixed
- **CI was red on every run.** Root cause: `mvnw` had lost its executable
  bit (`-rw-r--r--` instead of `-rwxr-xr-x`), so `./mvnw` failed immediately
  with "Permission denied" before Maven ever ran. Fixed in the repo and
  added a defensive `chmod +x mvnw` step in the workflow in case a future
  clone/fork drops the bit again (common on Windows checkouts without
  `core.fileMode`).
- `@SpringBootTest` in both modules boots the full Spring context, which
  needs a reachable MySQL datasource — there was none in CI, so the context
  (and therefore the build) failed even after the permissions fix. The
  workflow now runs a real `mysql:8.0` service container per job with
  credentials matching each module's `.env.example` defaults, so
  `contextLoads()` actually connects, runs Hibernate `ddl-auto=update`
  against an empty schema, and passes — a genuine green check, not a
  skipped one.

### Added (this round)
- Portfolio-grade README: SVG banner, badge row, anchored nav, Mermaid
  architecture diagram, configuration reference table, grouped/collapsible
  screenshot gallery, Demo Video and Live Demo placeholders, and a Roadmap
  separate from Future Enhancements.
- `assets/banner.svg`.

### Changed
- Restructured the project into a two-module repo: `insurance-portal` and
  `insurance-service`.
- Externalized all database, mail, and admin credentials to environment
  variables via `.env.example` (previously hardcoded in
  `application.properties`, including a live Gmail app password).
- Replaced the hardcoded Windows PDF output path
  (`C:\Users\...\OneDrive\Desktop\HealthInsurance`) with a configurable,
  relative `PDF_OUTPUT_DIR`.
- Rewrote the README, added architecture/deployment/development docs.

### Removed
- Compiled build artifacts (`target/`) from version control.
- JVM crash log (`hs_err_pid*.log`).
- Unused/duplicate scratch templates (`extra/`) and a duplicate top-level
  `security/` package left over from refactoring.
- Sample patient PDF reports containing real local file paths.

### Added
- `.gitignore`, `LICENSE` (MIT), `.editorconfig`
- `CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `SECURITY.md`
- GitHub Actions CI workflow (Maven build for both modules)
- Issue templates (bug report, feature request) and PR template
- `docs/` folder: architecture, folder structure, development guide,
  deployment guide, user guide, and a git-history credential cleanup guide

## [1.0.0] - Original project

Initial academic project: two Spring Boot services covering patient/hospital
insurance policy management, claims, appointments, ambulance, lab, and
pharmacy workflows.
