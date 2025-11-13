# Expense Tracker Application

A full-stack expense tracking application with features for income/expense logging, dashboard charts, user authentication, and monthly reports.

## Features

- User registration and authentication
- Income and expense logging
- Interactive dashboard with charts
- Monthly financial reports
- Data visualization with Chart.js

## Tech Stack

- **Backend**: Spring Boot (Java)
- **Frontend**: React.js
- **Database**: MySQL
- **Charting**: Chart.js
- **Build Tool**: Maven (backend), Vite (frontend)

## Project Structure

```
expense_tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expense/tracker/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── config/
│   │   └── resources/
│   └── test/
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   └── assets/
│   └── package.json
└── pom.xml
```

## Backend Setup

1. Install Java 11+ and Maven
2. Install MySQL and create a database named `expense_tracker`
3. Update database credentials in `src/main/resources/application.properties`
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm run dev
   ```

## API Endpoints

### User Management
- `POST /api/users/register` - Register a new user
- `GET /api/users/{username}` - Get user details

### Expenses
- `POST /api/expenses` - Create a new expense
- `GET /api/expenses/user/{userId}` - Get all expenses for a user
- `GET /api/expenses/{id}` - Get a specific expense
- `PUT /api/expenses/{id}` - Update an expense
- `DELETE /api/expenses/{id}` - Delete an expense

### Incomes
- `POST /api/incomes` - Create a new income
- `GET /api/incomes/user/{userId}` - Get all incomes for a user
- `GET /api/incomes/{id}` - Get a specific income
- `PUT /api/incomes/{id}` - Update an income
- `DELETE /api/incomes/{id}` - Delete an income

### Reports
- `GET /api/reports/monthly-summary/{userId}/{year}/{month}` - Get monthly financial summary

## Resume Highlight

Developed secure expense APIs in Java and interactive dashboard in React with Chart.js visualization.

## Development Notes

- The backend runs on port 8080
- The frontend runs on port 3000
- CORS is configured to allow requests from the frontend