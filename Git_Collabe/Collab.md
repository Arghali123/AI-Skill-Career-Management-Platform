## Practical Example of Working in the Collab

Let's pretend you both are building the **AI Skill & Career Management Platform** from today.

---

# 👥 Example: You + Niraj working together

Your team:

```text
You (Daenish)
        +
Niraj
        ↓
AI Skill & Career Management Platform
        ↓
GitHub Repository
```

Repository:

```text
AI-Skill-Career-Management-Platform
```

---

# 1. First day — You create the project

You create the repository:

```text
GitHub
└── AI-Skill-Career-Management-Platform
```

You add Niraj as a collaborator.

Your local project:

```text
AI-Skill-Career-Management-Platform/
│
├── frontend/
├── backend/
├── README.md
└── .gitignore
```

You push it:

```bash
git add .
git commit -m "Initial project setup"
git push origin main
```

Now both of you can access the same project.

---

# 2. You divide the work

Suppose you decide:

### You

```text
Authentication
```

### Niraj

```text
User Profile
```

So you tell Niraj:

> "I'll work on authentication and you work on the user profile."

This is important because you shouldn't both randomly edit the same files.

---

# 3. You create your branch

You **never directly work on `main`**.

You do:

```bash
git checkout main
git pull origin main
git checkout -b feature/authentication
```

Now your computer looks like:

```text
main
  │
  └── feature/authentication
```

You work on:

```text
backend/
└── authentication/
```

---

# 4. Niraj creates his branch

Niraj first gets the latest project:

```bash
git checkout main
git pull origin main
```

Then:

```bash
git checkout -b feature/user-profile
```

His computer:

```text
main
  │
  └── feature/user-profile
```

Now:

```text
             GitHub
                │
              main
             /    \
            /      \
           ↓        ↓
   Daenish's       Niraj's
 authentication    profile
      branch        branch
```

You can both work **at the same time**.

---

# 5. You work on authentication

You create:

```text
backend/
└── src/
    └── .../
        ├── AuthController.java
        ├── AuthService.java
        └── User.java
```

After finishing:

```bash
git status
```

Then:

```bash
git add .
```

Commit:

```bash
git commit -m "Add user authentication"
```

Push:

```bash
git push -u origin feature/authentication
```

Now your branch is on GitHub.

---

# 6. Niraj works at the same time

Niraj creates:

```text
frontend/
└── src/
    ├── pages/
    │   └── Profile.jsx
    └── components/
        └── ProfileCard.jsx
```

He commits:

```bash
git add .
git commit -m "Add user profile page"
```

Then:

```bash
git push -u origin feature/user-profile
```

Now GitHub has:

```text
main
│
├── feature/authentication
│
└── feature/user-profile
```

Both of you have uploaded your work.

---

# 7. You create a Pull Request

You go to GitHub.

You'll see something like:

```text
feature/authentication
        ↓
      main
```

Click:

**Compare & pull request**

Your PR:

```text
Title:
Add user authentication

Description:

- Added registration
- Added login
- Added JWT authentication
- Added authentication service
```

Then create the Pull Request.

---

# 8. Niraj reviews your code

This is where group work becomes different from individual work.

Niraj opens your Pull Request.

He checks:

```text
AuthController.java
AuthService.java
User.java
```

Suppose he finds:

```text
Password validation is missing.
```

He can leave a comment:

> "Can we add password validation here?"

You receive the comment.

You fix it.

```bash
git add .
git commit -m "Add password validation"
git push
```

You **don't need to create another Pull Request**.

The existing PR automatically updates.

---

# 9. Niraj approves your Pull Request

After checking again, Niraj clicks:

```text
Approve
```

Then the PR can be merged:

```text
feature/authentication
          ↓
        main
```

Now authentication is part of the main project.

---

# 10. Niraj's Pull Request

Niraj also creates:

```text
feature/user-profile
          ↓
        main
```

You review it.

You notice something:

```text
Profile page doesn't handle empty profile information.
```

You comment:

> "Please add a message when the user doesn't have profile information."

Niraj fixes it and pushes again.

You review it.

Then:

```text
Approve
   ↓
Merge
```

Now:

```text
main
│
├── Authentication
└── User Profile
```

---

# 11. Now you want to start another task

This is where `git pull` becomes very important.

Suppose Niraj's profile feature was merged.

Your local `main` might still be:

```text
main
└── Authentication
```

But GitHub's `main` is:

```text
main
├── Authentication
└── User Profile
```

Before starting your next task:

```bash
git checkout main
git pull origin main
```

Now your computer has Niraj's latest work.

Then create your next branch:

```bash
git checkout -b feature/skill-management
```

---

# 12. Now imagine a bigger project

After a few weeks, your team might have:

```text
main
│
├── Authentication
├── User Profile
├── Skill Management
├── Skill Assessment
├── Career Recommendation
├── Learning Path
├── Job Recommendation
├── Payment
├── Dashboard
└── Admin Panel
```

But you don't build all of this directly on `main`.

You work like:

```text
                     main
                       │
        ┌──────────────┼──────────────┐
        ↓              ↓              ↓
 authentication   skill-management   dashboard
        │              │              │
        ↓              ↓              ↓
       PR             PR             PR
        │              │              │
        └──────────────┼──────────────┘
                       ↓
                      main
```

---

# 13. Example of a full working day

Let's say today you have been assigned:

> **Build Skill Assessment API**

### Step 1

Get latest code:

```bash
git checkout main
git pull origin main
```

### Step 2

Create branch:

```bash
git checkout -b feature/skill-assessment
```

### Step 3

Write code.

### Step 4

Check your changes:

```bash
git status
```

### Step 5

Commit:

```bash
git add .
git commit -m "Add skill assessment API"
```

### Step 6

Push:

```bash
git push -u origin feature/skill-assessment
```

### Step 7

Create Pull Request.

### Step 8

Niraj reviews.

### Step 9

You fix any requested changes.

### Step 10

Niraj approves.

### Step 11

Merge into `main`.

### Step 12

Next time you start:

```bash
git checkout main
git pull origin main
```

And repeat.

---

# 14. What happens if you both change the same file?

This is a very common situation.

Suppose both of you edit:

```text
UserService.java
```

You change:

```java
public void updateUser() {
    // your code
}
```

Niraj also changes the same area:

```java
public void updateUser() {
    // Niraj's code
}
```

Git may produce:

```text
CONFLICT
```

You'll see something similar to:

```text
<<<<<<< HEAD
Your changes
=======
Niraj's changes
>>>>>>> main
```

You then decide which code should remain, or combine both.

For example:

```java
public void updateUser() {
    // combined correct implementation
}
```

Then:

```bash
git add .
git commit -m "Resolve merge conflict"
git push
```

We'll practice this separately because **merge conflicts are an important part of team Git**.

---

# 15. Very important difference

### Individual project

You might do:

```text
Code
 ↓
git add
 ↓
git commit
 ↓
git push
```

### Group project

You'll normally do:

```text
Pull latest main
       ↓
Create branch
       ↓
Write code
       ↓
Commit
       ↓
Push branch
       ↓
Pull Request
       ↓
Code review
       ↓
Fix comments
       ↓
Approval
       ↓
Merge into main
```

That's the workflow I want you and Niraj to practice.

---

# 16. One more realistic example

Imagine your team gets these tasks:

| Task | Person | Branch |
|---|---|---|
| Login/Register | You | `feature/authentication` |
| User Profile | Niraj | `feature/user-profile` |
| Skill Management | You | `feature/skill-management` |
| Dashboard | Niraj | `feature/dashboard` |
| Skill Assessment | Both | Separate branches |
| AI Recommendation | Both | Separate branches |
| Payment | You | `feature/payment` |

For the **AI Recommendation** module, for example:

You:

```text
feature/ai-recommendation-backend
```

Niraj:

```text
feature/ai-recommendation-frontend
```

Then:

```text
You ──→ Backend PR ──┐
                     ├──→ main
Niraj → Frontend PR ─┘
```

This is a very common way for two developers to work on the same feature.

---

# 17. The golden rules for you and Niraj ⭐

Remember these:

```text
1. Don't normally code directly on main.

2. Always pull before starting a new task.

3. One task = one feature branch.

4. Make small, meaningful commits.

5. Push your branch to GitHub.

6. Use Pull Requests.

7. Review each other's code.

8. Don't blindly approve code.

9. Pull main regularly.

10. Don't commit passwords, API keys, .env files, etc.
```

### Your basic commands will eventually become second nature:

```bash
git checkout main
git pull origin main

git checkout -b feature/my-task

# write code...

git add .
git commit -m "Add my feature"
git push -u origin feature/my-task
```

Then:

```text
GitHub → Pull Request → Review → Merge
```

---

## 🎯 How I suggest we learn this

Instead of only reading about collaboration, we can **simulate an actual 2-person project workflow** using your AI project.

We'll do it in this order:

```text
Stage 1 → Create repository
Stage 2 → Add Niraj
Stage 3 → You clone/push project
Stage 4 → Niraj clones project
Stage 5 → You create a feature branch
Stage 6 → Niraj creates a feature branch
Stage 7 → Both make different changes
Stage 8 → Push branches
Stage 9 → Create Pull Request
Stage 10 → Review each other's code
Stage 11 → Merge
Stage 12 → git pull after teammate's changes
Stage 13 → Intentionally create a merge conflict
Stage 14 → Resolve the conflict
Stage 15 → GitHub Issues + project management
Stage 16 → GitHub Actions/CI-CD
```

**The most useful next step is to actually perform Stage 1–4 with your real repository and Niraj's GitHub account**, so you'll experience exactly what happens on both computers.