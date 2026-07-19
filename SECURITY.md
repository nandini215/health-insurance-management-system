# Security Policy

## Supported Versions

This is a portfolio / learning project without formal release branches.
Security fixes are applied to `main` only.

## Reporting a Vulnerability

If you discover a security vulnerability, **please do not open a public
issue.** Instead:

1. Open a [GitHub Security Advisory](../../security/advisories/new) for this
   repository, or
2. Email the maintainer directly (see the Author section of the README).

Please include:

- A description of the vulnerability and its potential impact
- Steps to reproduce
- Any relevant logs or screenshots

You can expect an initial response within a few days.

## Known Security Notes

This project was originally built as an academic exercise and has a few
things worth knowing before any real deployment:

- **Passwords are stored with BCrypt** via Spring Security, but the sample
  database seed data (if you load any) should be treated as throwaway test
  data, never production data.
- **Secrets are externalized** to environment variables (`.env.example` in
  each module) — never commit a real `.env` file or a real database dump.
- **HTTPS/TLS termination** is expected to be handled by a reverse proxy
  (e.g. Nginx) in any real deployment; the apps themselves serve plain HTTP.
- This project has **not been audited** for production use in a real
  insurance/healthcare context and should not handle real patient data
  without a proper security and compliance review (e.g. HIPAA-equivalent
  requirements in your jurisdiction).
