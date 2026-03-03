# CREATE
curl -X POST http://localhost:8080/students -H "Content-Type: application/json" -d '{"id":1,"name":"Ivan","email":"ivan@example.com"}'

# READ
curl -X GET http://localhost:8080/students/1

# UPDATE
curl -X PUT http://localhost:8080/students/1 -H "Content-Type: application/json" -d '{"name":"Ivan Petrov","email":"ivanp@example.com"}'

# DELETE
curl -X DELETE http://localhost:8080/students/1