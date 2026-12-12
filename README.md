# epam-api-tests

API tests for https://jsonplaceholder.typicode.com/users (EPAM Automated Testing in Java, REST API task).

Stack: Java 21, Maven, JUnit 6, Rest Assured, Jackson.

## Run

```
mvn test
```

## Structure

```
src/test/java/com/epam/training/student_arkadii_ilinov/
  model/     User record used as request body
  service/   BaseService (base URI, content type) and UsersService (requests to /users)
  test/      UsersTest - status code, header and body checks
             UsersCrudTest - create, get, update, delete (bonus task)
```