#!/bin/bash
# ============================================================
# Git Hands-On Exercise 2: Branching & Merging
# ============================================================

echo "=== Git HOL 2: Branching and Merging ==="

# Create and switch to feature branch
git checkout -b feature/login

# Create login feature files
echo "function login(user, pass) { return user === 'admin'; }" > login.js
git add login.js
git commit -m "feat: Add login function"

# Add login validation
echo "function validateLogin(user, pass) { return pass.length >= 8; }" >> login.js
git add login.js
git commit -m "feat: Add login validation"

# Switch back to main and merge
git checkout main
git merge feature/login -m "Merge feature/login into main"

# View branch history
git log --oneline --graph --all

echo "=== Git HOL 2 Complete ==="
