# Workout Tracker API

Spring Boot REST API for tracking workout sessions. Users register, log in, and manage only their own workouts through JWT-protected endpoints.

## Team Information

- Carson Christensen, CWID: 885402669

## Project Overview

This project implements a backend-only workout tracking API for CPSC 449. It includes JWT-based user registration and login, full CRUD operations for workout sessions, user-owned data isolation, a MySQL database schema with a `users` to `workout_sessions` one-to-many relationship, and Docker support for running the Spring Boot application from a container.

## Demo Video

(https://youtu.be/u2xycg7NZDw)





## Prerequisites

- Java 21
- Maven 3.9+
- Docker Desktop
- MySQL 8+
- Postman or curl

## Database Setup

Create a MySQL database before starting the app:

```sql
CREATE DATABASE workout_tracker;
```

The application uses Hibernate to create/update the required tables.

## Build The Docker Image

Run from the project root:

```bash
docker build -t workout-tracker-api:1.0 .
```

## Run The Application From Docker

Replace the MySQL username, password, and JWT secret if needed. The JWT secret must be at least 32 characters.

```bash
docker run -d --name workout-tracker-api \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/workout_tracker \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=password \
  -e JWT_SECRET=change-me-change-me-change-me-change-me \
  -e JWT_EXPIRATION_MS=86400000 \
  workout-tracker-api:1.0
```

Check that Spring Boot started:

```bash
docker logs workout-tracker-api
```

Stop and remove the container when finished:

```bash
docker stop workout-tracker-api
docker rm workout-tracker-api
```

## API Endpoints

Public endpoints:

- `POST /api/auth/register`
- `POST /api/auth/login`

Protected workout endpoints require `Authorization: Bearer <token>`:

- `POST /api/workouts`
- `GET /api/workouts`
- `GET /api/workouts/{id}`
- `PUT /api/workouts/{id}`
- `DELETE /api/workouts/{id}`

## Postman Examples

The importable Postman collection is available at [`docs/postman/workout-tracker-api.postman_collection.json`](docs/postman/workout-tracker-api.postman_collection.json).

### Register

`POST http://localhost:8080/api/auth/register`

```json
{
  "username": "carson",
  "email": "carson@example.com",
  "password": "password123"
}
```

Successful response: `201 Created`

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### Login

`POST http://localhost:8080/api/auth/login`

```json
{
  "email": "carson@example.com",
  "password": "password123"
}
```

Successful response: `200 OK`

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### Create Workout

`POST http://localhost:8080/api/workouts`

Header:

```text
Authorization: Bearer <token>
```

Body:

```json
{
  "exerciseName": "Bench Press",
  "durationMinutes": 45,
  "sets": 4,
  "reps": 8,
  "weight": 135.0,
  "workoutDate": "2026-05-12",
  "notes": "Felt strong today"
}
```

Successful response: `201 Created`

### Read All Workouts

`GET http://localhost:8080/api/workouts`

Header:

```text
Authorization: Bearer <token>
```

Successful response: `200 OK`

### Read One Workout

`GET http://localhost:8080/api/workouts/1`

Header:

```text
Authorization: Bearer <token>
```

Successful response: `200 OK`

### Update Workout

`PUT http://localhost:8080/api/workouts/1`

Header:

```text
Authorization: Bearer <token>
```

Body:

```json
{
  "exerciseName": "Bench Press",
  "durationMinutes": 50,
  "sets": 5,
  "reps": 8,
  "weight": 140.0,
  "workoutDate": "2026-05-12",
  "notes": "Added one set"
}
```

Successful response: `200 OK`

### Delete Workout

`DELETE http://localhost:8080/api/workouts/1`

Header:

```text
Authorization: Bearer <token>
```

Successful response: `200 OK`

## Tested API Request/Response Screenshots

The following screenshots were generated from live requests against the Dockerized API:

### Register

<img width="1011" height="708" alt="Screenshot 2026-05-13 at 6 50 49 pm" src="https://github.com/user-attachments/assets/6238d867-2b70-4657-bcf1-74720edb65a3" />

### Login

<img width="625" height="662" alt="Screenshot 2026-05-13 at 6 52 41 pm" src="https://github.com/user-attachments/assets/16ab4dbc-5b0b-4e3c-bd36-83cac8493058" />

### Create Workout

<img width="629" height="727" alt="Screenshot 2026-05-13 at 6 53 04 pm" src="https://github.com/user-attachments/assets/3e6e9d39-0b9c-4341-b404-e6e5e2bb19b5" />



### Read All Workouts

<img width="638" height="701" alt="Screenshot 2026-05-13 at 6 53 27 pm" src="https://github.com/user-attachments/assets/749186bb-d983-478f-9d5a-b240a559ddef" />

### Update Workout

<img width="641" height="707" alt="Screenshot 2026-05-13 at 6 53 50 pm" src="https://github.com/user-attachments/assets/8c8b7c37-946b-4445-af6c-4953998503a7" />



### Delete Workout

<img width="630" height="703" alt="Screenshot 2026-05-13 at 6 54 21 pm" src="https://github.com/user-attachments/assets/16066c14-1b48-474d-a4b8-0870c24052f5" />



