# 🧠 Jenkins Shared Library — Learn From 0️⃣ to 🔥 Hero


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

vars      → simple reusable pipeline functions
src       → advanced Groovy classes (enterprise style)
resources → supporting files like yaml/json/scripts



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

# ✔ What is src/?

* This folder is used to store Groovy classes (proper code like Java packages).
It is useful when:

Project becomes big

Code gets complex

You want professional structure

You want reusable helper classes

You want OOP style CI/CD framework

This behaves just like Java package structure.

📌 Example Structure

    src/
    └── com/company/utils/Helper.groovy

📌 Example Code

src/com/company/utils/Helper.groovy

    package com.company.utils

    class Helper {

        static def printInfo(message) {
            println "INFO: ${message}"
        }

        static def printWarning(message) {
            println "WARNING: ${message}"
        }
    }

📌 How to Use in Jenkinsfile
    @Library('jenkins-shared-library') _

    import com.company.utils.Helper

    pipeline {
      agent any

      stages {
        stage("Demo") {
          steps {
            script {
              Helper.printInfo("Build started")
              Helper.printWarning("This is just a simulation")
            }
          }
        }
      }
    }

Real company usage examples:

    Parsing JSON

    Building dynamic deployment file content

    Complex validations

    Standard logging framework

    Security utilities

    Formatting stages

    Custom Jenkins DSL logic

✔ What is resources/?

This folder is used to store non-code files, such as:

    YAML

    JSON

    Shell scripts

    Configuration files

    Kubernetes manifests

    Terraform variables

    Helm templates

These files can be loaded dynamically during pipeline execution.

📌 Example Structure
resources/
 ├── k8s/deployment.yaml
 ├── json/app-config.json
 └── scripts/setup.sh

📌 How to Load Resource File

We use:

    libraryResource('path/file')

📌 Example: Load YAML

    def yamlContent = libraryResource('k8s/deployment.yaml')
    echo yamlContent
