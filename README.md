# Wiremit Cash Transfers

A Spring Boot REST API for managing customer money transfers, with a React frontend and PostgreSQL database.

## 1. How to Start the Service

**Requirements:** Java 21, Docker Desktop and Docker Compose.

1. Clone the repository:
   ```bash
   git clone https://github.com/Microsmarumbi/wiremit-cash-transfers.git
   cd wiremit-cash-transfers
   ```

2. Create a `.env` file from the example:
   ```bash
   copy .env.example .env
   ```
   Set your PostgreSQL password in `.env`.

3. Start the application:
   ```bash
   docker compose up --build -d
   ```

4. Check the API health:
   ```text
   http://localhost:8081/health
   ```

5. Start the frontend:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

   Open the frontend at `http://localhost:5174`.

## 2. How to Run the Tests

From the project root, run:

```bash
.\mvnw.cmd test
```

The tests cover transfer creation, fee calculation and validation.

## 3. What I Would Do Next

- Add authentication and authorization.
- Integrate a real payment provider.
- Add more automated tests, including integration tests.
- Improve frontend validation and user experience.
