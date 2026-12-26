# Expense Tracker

A simple Spring Boot web app for recording and reviewing expenses. The dashboard shows monthly spending, transaction count, average expense, category totals, and searchable recent activity. Expenses can be added and deleted from the browser.

## Requirements

- Java 21 or newer
- Maven 3.9 or newer

## Run locally

From the project directory:

```powershell
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

By default, the app uses a file-based H2 database at `./data/expenses`. The database is created automatically and is ignored by Git.

## Deploy to Render with H2

1. Create a Render **Web Service** from this repository's `main` branch.
2. Select the **Docker** runtime. Render uses the included `Dockerfile`.
3. Add a persistent disk mounted at `/var/data`.
4. Add this environment variable:

   | Key | Value |
   | --- | --- |
   | `SPRING_DATASOURCE_URL` | `jdbc:h2:file:/var/data/expensetrackerdb` |

5. Deploy the service and open the URL Render provides.

Use one service instance with H2. Without a persistent disk, the database file may be lost when the service is redeployed or restarted.
