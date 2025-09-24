# Profile CRUD (Spring Boot)

A minimal Spring Boot REST API to create, list, update, and delete Profiles.

## Run

```bash
mvn spring-boot:run
```

App starts on http://localhost:8080

H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:profilesdb`, user: `sa`, password: empty)

## Endpoints

- `GET    /api/profiles` — list
- `GET    /api/profiles/{id}` — get one
- `POST   /api/profiles` — create
- `PUT    /api/profiles/{id}` — update
- `DELETE /api/profiles/{id}` — delete

### Sample cURL

```bash
curl -X POST http://localhost:8080/api/profiles   -H "Content-Type: application/json"   -d '{"name":"Ankit Saini","email":"ankit@example.com","phone":"+61 400 000 000"}'

curl http://localhost:8080/api/profiles

curl -X PUT http://localhost:8080/api/profiles/1   -H "Content-Type: application/json"   -d '{"name":"Ankit S.","email":"ankit@example.com","phone":"+61 410 111 111"}'

curl -X DELETE http://localhost:8080/api/profiles/1 -i
```
