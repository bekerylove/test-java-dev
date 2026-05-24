# test-java-dev

User management REST API (Spring Boot 3.5 / Java 21, in-memory storage).

## Run

```bash
mvn spring-boot:run
# or
mvn clean package
java -jar target/test-java-dev-0.0.1-SNAPSHOT.jar
```

App listens on **http://localhost:8081**

## Endpoints

| Method | Path | Status codes |
|---|---|---|
| GET | `/users` | 200 |
| GET | `/users/{id}` | 200, 404 |
| POST | `/users` | 201, 400 |
| PUT | `/users/{id}` | 200, 400, 404 |
| DELETE | `/users/{id}` | 204, 404 |

Body fields: `id, name, username, email, phone, website`
Required on POST/PUT: `name`, `username`, `email` (valid email format)

## Sample requests

```bash
curl http://localhost:8081/users
curl http://localhost:8081/users/1

curl -X POST http://localhost:8081/users \
  -H "Content-Type: application/json" \
  -d '{"name":"New User","username":"newuser","email":"new@example.com","phone":"123","website":"example.com"}'

curl -X PUT http://localhost:8081/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated","username":"upd","email":"upd@example.com"}'

curl -X DELETE http://localhost:8081/users/1 -i
```

## Test

```bash
mvn test
```

## Docker

```bash
docker build -t test-java-dev .
docker run -p 8081:8081 test-java-dev
```
