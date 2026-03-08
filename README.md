# Spring Demo Project

This is a simple Spring Boot demonstration project providing a RESTful user management API.

## Features
- **Add User**: `POST /user`
- **Get User**: `GET /user/{id}`
- **Edit User**: `PUT /user`
- **Delete User**: `DELETE /user/{id}`

## Request & Response Format
**Add / Edit User (UserDTO)**
```json
{
    "username": "kaze_user",
    "password": "password123",
    "email": "user@example.com",
    "phone": "13800138000"
}
```

## Running the Application
```bash
# On Windows
./mvnw spring-boot:run
```
