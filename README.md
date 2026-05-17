# SimpleBooksAPIFramework

API Automation Framework developed using REST Assured, Java, TestNG, and Maven for testing the Simple Books API.

## Tech Stack

- Java
- REST Assured
- TestNG
- Maven
- Git
- GitHub

## Project Features

- CRUD API Testing
- GET API Testing
- POST API Testing
- PATCH API Testing
- DELETE API Testing
- API Chaining
- Dynamic Token Generation
- Dynamic Order ID Handling
- POJO Payload Implementation
- Reusable RequestSpecification
- BaseTest Framework Design
- Positive & Negative Scenarios
- TestNG Suite Execution

## Framework Structure

```text id="jlwm4u"
src/test/java
│
├── api.base
├── api.endpoints
├── api.payloads
├── api.testcases
├── api.utilities
```

## APIs Covered

- Get Status API
- Get All Books API
- Generate Token API
- Create Order API
- Get Single Order API
- Update Order API
- Delete Order API

## Run Test Suite

Run using TestNG Suite:

```text id="jlwm80"
testng.xml
```

Or using Maven:

```bash id="jlwmb8"
mvn test
```

## Author

Manikandan