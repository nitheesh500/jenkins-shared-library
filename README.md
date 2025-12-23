# 🧠 Jenkins Shared Library — Learn From 0️⃣ to 🔥 Hero

This README is written for beginners — no assumptions, no confusion, no shortcuts.
Read it once → You will understand Shared Libraries completely.

---

## ❓ What Problem Are We Solving?
Companies have multiple Jenkins pipelines repeating same logic:
- Build
- Test
- Deploy
- Notifications
- Security Scanning

Updating the logic = editing many pipelines 😫

---

## ✅ Solution → Jenkins Shared Library
A **central Git repo** that stores reusable Jenkins pipeline code.

Then instead of repeating logic, pipelines simply call functions like:
```
buildStage()
testStage()
deployStage()
```

---

## 👨‍💻 Who Creates Shared Library?
DevOps Engineers

## 👨‍💼 Who Uses It?
Developers, QA, CI/CD pipelines

---

## 📂 Folder Structure
```
jenkins-shared-library/
 ├── vars/
 │     ├── buildStage.groovy
 │     ├── testStage.groovy
 │     └── deployStage.groovy
 ├── src/
 └── resources/
```

👉 Focus mainly on **vars/** for now.

---

## 🔥 What Is Inside vars/?
Every file becomes a reusable pipeline function.

Example:
```
vars/helloWorld.groovy
```

Inside it:
```
def call() {
  echo "Hello from Shared Library"
}
```

In Jenkinsfile:
```
helloWorld()
```

---

## 🚨 VERY IMPORTANT RULE
Filename = Function name  
call() = Function body

---

## ✔ Practical Example

### Shared Library Repo
Create:
```
jenkins-shared-library/vars/helloWorld.groovy
```
Add:
```
def call() {
  echo "Hello from Shared Library"
}
```

---

## Step 2 — Configure in Jenkins
Manage Jenkins → Configure System → Global Pipeline Libraries

Library Name:
```
jenkins-shared-library
```

Version:
```
master
```

Repo URL:
Your shared library repo

Save ✔

---

## Step 3 — Use in Jenkinsfile
```
@Library('jenkins-shared-library') _

pipeline {
  agent any
  stages {
    stage("Demo") {
      steps { helloWorld() }
    }
  }
}
```

Output:
```
Hello from Shared Library
```

🎉 Done

---

## 🧠 Interview Answers

### What is Jenkins Shared Library?
Central reusable Jenkins pipeline logic repo to avoid duplication and ensure standardization.

### What is call()?
Special method inside vars files. Jenkins automatically executes call() when you invoke the file name as a function.

---

## 🎯 Summary
You now understand:
✔ Why Shared Library exists
✔ Who uses it
✔ Folder structure
✔ What vars does
✔ What call() is
✔ Full working example
✔ Interview ready explanation

Cake walk 🍰
