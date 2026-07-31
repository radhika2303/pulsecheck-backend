Test with curl (in the second terminal)

1. Create a monitor

curl -X POST http://localhost:8080/api/v1/monitors \
  -H "Content-Type: application/json" \
  -d '{"name":"My Portfolio","url":"https://example.com","checkIntervalSeconds":60}'

Expected: a 201-style JSON response with your monitor, including a generated id and createdAt.

------

2. Get all monitors

curl http://localhost:8080/api/v1/monitors

Expected: a JSON array containing the monitor you just created.

-------

3. Get by ID (use the actual id returned from step 1)

curl http://localhost:8080/api/v1/monitors/1

-----

4. Test validation failure (missing required name)

curl -X POST http://localhost:8080/api/v1/monitors \
  -H "Content-Type: application/json" \
  -d '{"url":"https://example.com","checkIntervalSeconds":60}'

Expected: a 400 Bad Request — this confirms @Valid is working.

-----

5. Test the not-found case (an ID that doesn't exist)

curl http://localhost:8080/api/v1/monitors/999

Expected right now: an ugly 500 with a raw stack trace (since we haven't added proper exception handling yet — this is intentional, we'll fix it next).

-----


6. Update

curl -X PUT http://localhost:8080/api/v1/monitors/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated Name","url":"https://example.com","checkIntervalSeconds":120}'

-----


7. Delete

curl -X DELETE http://localhost:8080/api/v1/monitors/1

Expected: 204 No Content, empty body.

------

8. Confirm it's gone

curl http://localhost:8080/api/v1/monitors

Should now return an empty array [].


=========

./mvnw clean compile    -> to compile the project
docker-compose up -d    -> run this to up postgres and rest of the docker services up BEFORE running project
./mvnw spring-boot:run  -> to run the project
