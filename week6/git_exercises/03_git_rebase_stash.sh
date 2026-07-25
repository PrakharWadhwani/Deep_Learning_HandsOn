#!/bin/bash
# ============================================================
# Git Hands-On Exercise 3: Rebase & Stashing
# ============================================================

echo "=== Git HOL 3: Rebase and Stashing ==="

# Create feature branch
git checkout -b feature/dashboard

echo "Dashboard component v1" > dashboard.js
git add dashboard.js
git commit -m "feat: Add dashboard component"

# Stash work-in-progress
echo "Dashboard component v2 - WIP" > dashboard.js
git stash save "WIP: Dashboard improvements"

# Verify working directory is clean
git status

# Apply stash
git stash pop
git add dashboard.js
git commit -m "feat: Improve dashboard component"

# Rebase onto main
git checkout main
echo "Updated README" >> README.md
git add . && git commit -m "docs: Update README"

git checkout feature/dashboard
git rebase main

# View linear history
git log --oneline --graph

echo "=== Git HOL 3 Complete ==="
