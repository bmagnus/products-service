# Products Service
This is a simple service to view and manage a list of products.

## How To

### Build the service
Make sure you have Java 21 and that your JAVA_HOME env variable is set.

Run the database:
```bash
./scripts/run-db.sh
```
This will run a Postgres Docker container that exposes port 5433.

```bash
./gradlew clean build
./gradlew bootRun
```

### Hit the running application
The application runs on localhost:8080

You can access the Swagger documentation at: http://localhost:8080/swagger-ui/index.html
to see the available endpoints and payload structure. Use the Swagger interface 
or your preferred API client to hit the application.

### Run the tests
```bash
./gradlew test
```