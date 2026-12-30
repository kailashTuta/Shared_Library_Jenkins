# Jenkins Shared Library

- Shared libraries in Jenkins Pipelines are reusable pieces of code that can be
  organized into functions and classes.
- These libraries allow you to encapsulate common logic, making it easier to
  maintain and share across multiple pipelines and projects.
- A shared library must be inside the **vars** directory in your GitHub repository.
- A shared library uses **Groovy** syntax and its file name ends with the
  **.groovy** extension.

## How to create and use shared library in Jenkins

### How to create Shared library

- Log in to your Jenkins dashboard.
  [Jenkins installation](https://www.jenkins.io/doc/book/installing/)
- Go to **Manage Jenkins** > **System** and search for
  **Global Trusted Pipeline Libraries**.

![Shared library configuration screen 1](./assests/Sharedlib-config-1.png)

- **Name:** Shared
- **Default version:** `<branch name>`
- **Project repository:** [kailashTuta/Shared_Library_Jenkins](https://github.com/kailashTuta/Shared_Library_Jenkins.git)

![Shared library configuration screen 2](./assests/Sharedlib-config-2.png)

### How to use it in Jenkins pipeline

- Go to your declarative pipeline
- Add **@Library('Shared') _** at the very first line of your Jenkins pipeline.

![Shared library usage in a Jenkins pipeline](./assests/shared-lib-in-pipeline.png)

**Note:** `@Library() _` is the syntax to use a shared library.
