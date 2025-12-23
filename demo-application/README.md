# Jenkins Shared Library - Real Time Echo Only Project (Beginner Friendly)

This project demonstrates how REAL companies use Jenkins Shared Library,
but everything works using ONLY echo statements.
So you do NOT need:
❌ Maven  
❌ Docker  
❌ SonarQube  
❌ Kubernetes  

It works anywhere.

------------------------------------------------------------
🔰 What You Will Understand
------------------------------------------------------------
✔ Real-time pipeline structure
✔ How shared library centralizes CI/CD
✔ How branches behave differently
✔ Echo-only simulated DevOps pipeline
✔ Interview ready explanation

------------------------------------------------------------
🏢 Real Time Scenario
------------------------------------------------------------
Company has multiple microservices:

- customer-service
- billing-service
- order-service
- authentication-service

Every project needs CI/CD pipeline.

Instead of repeating logic → Shared Library created.

------------------------------------------------------------
📁 Folder Structure
------------------------------------------------------------
echo-sharedlib-enterprise
│
├── demo-application
│     ├── Jenkinsfile
│     └── README.md (this file)
│
└── jenkins-shared-library
      ├── README.md
      └── vars
            ├── buildStage.groovy
            ├── testStage.groovy
            └── deployStage.groovy

------------------------------------------------------------
🧠 Core Concept To Remember
------------------------------------------------------------
In Jenkins Shared Library:

If a vars file has call(), 
then filename becomes a function.
File Name  = Function Name
call()     = Function Body

So:
vars/buildStage.groovy  → buildStage() usable in Jenkinsfile

❓ What if we DO NOT use call() ?

Then Jenkins cannot automatically map filename to function. 

      buildStage()
Instead, you must call method explicitly.

      buildStage.customBuild("app1")

------------------------------------------------------------
⚙ Step 1 — Configure Shared Library in Jenkins
------------------------------------------------------------
Jenkins UI →

Manage Jenkins
→ Configure System
→ Global Pipeline Libraries

Add Library

Library Name:
jenkins-shared-library

Default Version:
main

Retrieval Method:
Modern SCM

SCM:
Git

Repository URL:
<repo path where this library exists>

Save ✔

------------------------------------------------------------
⚙ Step 2 — Jenkinsfile Uses Shared Library
------------------------------------------------------------
      /Jenkinsfile already imports shared library.

It simply calls reusable stages instead of writing big logic.

------------------------------------------------------------
⚙ Step 3 — When Pipeline Runs
------------------------------------------------------------
Output looks like this:

=== Pipeline Started ===
Branch detected: dev

Executing BUILD Stage using Shared Library
Building application for branch: dev (echo only)

Executing TEST Stage using Shared Library
Running test simulation for branch: dev
All tests passed (simulated)

Executing DEPLOY Stage using Shared Library
This is DEV branch, deploying to QA (echo only)

=== Pipeline Finished ===

------------------------------------------------------------
🌳 Branch Behavior (Multibranch Friendly)
------------------------------------------------------------
master  → Deploy to Production  
dev     → Deploy to QA  
feature/* → Deploy Preview  
others  → Generic Deploy  

------------------------------------------------------------
🎯 Interview Explanation
------------------------------------------------------------
"In our projects, we use Jenkins Shared Library to centralize CI/CD logic.
Instead of repeating build, test and deploy code inside every Jenkinsfile,
we store reusable pipeline stages in a separate shared library repository.
Applications simply import the library and call functions like buildStage(),
testStage() and deployStage(). This standardizes pipelines across teams,
reduces duplication, improves maintainability and makes it easy to update
pipeline behavior in one place instead of 40+ pipelines."

