@echo off
echo Starting Expense Tracker application...

echo Starting backend server...
start "Backend" cmd /k "mvn spring-boot:run"

echo Starting frontend server...
cd frontend
start "Frontend" cmd /k "npm run dev"
cd ..

echo Both servers started. Backend runs on port 8080, Frontend runs on port 3000
pause