# Inventory Management System
---

## Spring Boot Application
---

### Summary
It is an inventory management system that includes CRUD operations.<br/>

### Information
- Customized data can be retrieved from the products.

### Details
- The CI/CD pipelines in the `maven.yml` file run on every push to the `main` branch and on every pull request targeting the `main` branch.

### Tech Stack
---
- Java 25
- Spring Boot
- Spring Data JPA
- JUnit 5
- GraphQL
- MySQL
- Docker
- Github Actions

### Prerequisites
---
- Maven
- Docker

### Build & Run
---
You should run the below commands in order to run the application (Default port is 8080)

1) Create jar file
2) Create the image of the application via building
3) Run the containers

```
$ mvn clean install -D skipTests
$ docker-compose build
$ docker-compose up
```

### Debug
---
In order to debug the application, you should follow the below steps

1) Add Remote JVM Debug Configuration (You can use the default values that come in the debug configuration)
2) Run the containers
3) Start debugging on configured port (Default port is 5005)

### GraphiQL Page
---
In order to test the application, you should use the following URL to get metrics you may monitor.
`http://localhost:${PORT}/graphiql`

