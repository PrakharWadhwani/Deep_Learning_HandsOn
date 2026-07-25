#!/bin/bash
# ============================================================
# Git Hands-On Exercise 1: Repository Setup & Basic Operations
# ============================================================

echo "=== Git HOL 1: Initializing a Git Repository ==="

# Initialize a new repository
git init my-project
cd my-project

# Configure user
git config user.name "Prakhar Wadhwani"
git config user.email "prakhar@cognizant.com"

# Create initial files
echo "# My Project" > README.md
echo "console.log('Hello Git!');" > app.js
echo "node_modules/" > .gitignore

# Stage and commit
git add .
git commit -m "Initial commit: Added README, app.js, .gitignore"

# View log
git log --oneline

echo "=== Git HOL 1 Complete ==="
