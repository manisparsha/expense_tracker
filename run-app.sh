#!/bin/bash

# Script to run both backend and frontend of Expense Tracker application

echo "Starting Expense Tracker application..."

# Start backend (Spring Boot)
echo "Starting backend server..."
cd backend
mvn spring-boot:run &
BACKEND_PID=$!
cd ..

# Start frontend (React)
echo "Starting frontend server..."
cd frontend
npm run dev &
FRONTEND_PID=$!
cd ..

# Trap SIGINT to kill both processes
trap "kill $BACKEND_PID $FRONTEND_PID; exit 1" SIGINT

# Wait for both processes
wait $BACKEND_PID
wait $FRONTEND_PID