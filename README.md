# Task Management API

## Overview
Spring Boot REST API for user authentication and task management using JWT, Spring Security, and PostgreSQL.

## Features

### Authentication
- Register new user
- Login user
- JWT-based authentication

### Tasks
- Create task
- Get all tasks
- Get task by ID
- Update task
- Delete task

## API Endpoints

### Auth

POST /auth/register  
Register new user and return JWT token

POST /auth/login  
Authenticate user and return JWT token

### Tasks

POST /tasks  
Create a new task

GET /tasks  
Get all tasks

GET /tasks/{id}  
Get task by id

PATCH /tasks/{id}  
Update task

DELETE /tasks/{id}  
Delete task

## Authentication
Protected endpoints require:
Authorization: Bearer <token>

## Run Project

mvn spring-boot:run

## Swagger
http://localhost:8080/swagger-ui/index.html