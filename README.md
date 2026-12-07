# Distributed Webhook Delivery & Retry Engine

A Java 21 and Spring Boot backend for a webhook delivery engine. The API saves incoming webhook events in PostgreSQL with status `PENDING`. The backend has an HTTP delivery service, and automatic scheduling and retries are still in development.

## Project layout

- `backend/Retry-Engine/` contains the Spring Boot application and Maven Wrapper.
- `frontend/` is reserved for the frontend. It currently has no application code.

## Run the backend

Install JDK 21 and run a local PostgreSQL instance. Create a database named `webhook_retry_db` and use a PostgreSQL account with access to it.

Set the database configuration in PowerShell and start the backend.

```powershell
cd backend/Retry-Engine
$env:SPRING_DATASOURCE_URL = 'jdbc:postgresql://localhost:5432/webhook_retry_db'
$env:SPRING_DATASOURCE_USERNAME = '<database-user>'
$env:SPRING_DATASOURCE_PASSWORD = '<database-password>'
.\mvnw.cmd spring-boot:run
```

If the Windows wrapper fails to resolve the Maven cache, use an installed Maven and run `mvn spring-boot:run`. On macOS or Linux, export the same variables in your shell and run `./mvnw spring-boot:run`.

For local development, you can also set the uppercase variables in an ignored `backend/Retry-Engine/.env` file using one `NAME=value` entry per line.

The API listens on port 8080 by default. Send a JSON request to `POST /api/send` to create an event. Replace the example URL with a receiver you control.

```json
{
  "targetUrl": "https://example.com/webhooks",
  "eventType": "order.created",
  "payload": {
    "orderId": "123"
  }
}
```

A valid request returns HTTP `201 Created` with the webhook record.
