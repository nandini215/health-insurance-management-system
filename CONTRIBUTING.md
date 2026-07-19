# Contributing

Thanks for considering a contribution to the Health Insurance Management System.

## Getting started

1. Fork the repo and clone your fork.
2. Follow the [Development Guide](docs/DEVELOPMENT_GUIDE.md) to get both
   services running locally.
3. Create a branch off `main`: `git checkout -b feature/short-description`.

## Making changes

- Keep changes scoped to a single module (`insurance-portal` or
  `insurance-service`) where possible — it makes review easier.
- Match the existing code style (see `.editorconfig`).
- Never commit real credentials, a real `.env` file, or a database dump.
  Use `.env.example` as the template for any new config values.
- If you touch a public endpoint, template, or security config, add a short
  note to `CHANGELOG.md` under "Unreleased".

## Submitting a pull request

1. Push your branch and open a PR against `main`.
2. Fill out the PR template — mention which module(s) you touched.
3. Make sure CI (Maven build) passes for the module(s) you changed.
4. Be responsive to review feedback — small, focused PRs get merged faster.

## Reporting bugs / requesting features

Use the issue templates under **Issues → New Issue**. Include the module
name, steps to reproduce, and your environment where relevant.

## Code of Conduct

This project follows the [Code of Conduct](CODE_OF_CONDUCT.md). Please read
it before participating.
