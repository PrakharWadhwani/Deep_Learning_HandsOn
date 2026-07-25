# ============================================================
# Git Hands-On Exercise 4 & 5: Conflict Resolution & Tagging
# ============================================================

echo "=== Git HOL 4 & 5: Conflict Resolution & Tagging ==="

# Create branch for conflict simulation
git checkout -b feature/conflict-test
echo "Line modified in feature branch" > conflict.txt
git add conflict.txt
git commit -m "feat: Add line in feature branch"

git checkout main
echo "Line modified in main branch" > conflict.txt
git add conflict.txt
git commit -m "docs: Add line in main branch"

# Attempt merge (will conflict)
git merge feature/conflict-test || true

# Resolve conflict
echo "Line modified in both main and feature - Resolved" > conflict.txt
git add conflict.txt
git commit -m "fix: Resolve merge conflict in conflict.txt"

# Tagging release
git tag -a v1.0.0 -m "Release version 1.0.0"
git tag

echo "=== Git HOL 4 & 5 Complete ==="
