# Removing Leaked Credentials From Git History

The original `application.properties` files in this project contained a
**real Gmail address and app password**, plus default DB/admin credentials.
Those have been removed from the current files and replaced with environment
variables (see `.env.example` in each module).

**That alone is not enough.** If this code was ever committed to git before
with the real secrets inside, those secrets are still recoverable from the
repo's history even after being deleted from the latest commit. You have two
safe options:

## Option A (recommended): start a fresh repository

If this codebase has no git history you care about preserving (e.g. you're
publishing it for the first time), just initialize a brand-new repo from
this cleaned copy — there's no history to purge:

```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/<username>/<repository>.git
git push -u origin main
```

## Option B: purge secrets from existing history

If you have an existing repo (local or already pushed) with commits
containing the real credentials, rewrite history with
[`git filter-repo`](https://github.com/newren/git-filter-repo) (the
BFG/`git filter-branch` approach also works but is slower and less safe):

```bash
# 1. Install git-filter-repo
pip install git-filter-repo   # or: brew install git-filter-repo

# 2. From a fresh clone of the repo (filter-repo requires this)
git clone --mirror https://github.com/<username>/<repository>.git
cd <repository>.git

# 3. Remove the specific secret strings from all history
git filter-repo --replace-text <(cat <<'EOF2'
dqcpctcpfklbnxxo==>REDACTED_MAIL_PASSWORD
javateam2022@gmail.com==>REDACTED_MAIL_USERNAME
EOF2
)

# 4. Force-push the rewritten history
git push --force --all
git push --force --tags
```

## After either option

1. **Rotate the exposed Gmail app password immediately** at
   https://myaccount.google.com/apppasswords — revoke the old one and
   generate a new one, since it may already have been exposed if this repo
   (or a fork/clone/CI log) was ever public.
2. Change the default `spring.security.user.password` / DB `root` password
   in your real `.env` — the values in `.env.example` are placeholders only.
3. Double-check `.gitignore` is committed **before** your first push so `.env`
   files never get picked up.
