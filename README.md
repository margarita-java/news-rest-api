# News REST API

Educational REST API project for managing news, categories, users and comments.  
Built with Spring Boot as part of a практической работы.

---

## 📌 Features

- CRUD operations for users
- CRUD operations for categories
- CRUD operations for news
- CRUD operations for comments
- Pagination for all list endpoints (except comments)
- Filtering news by author and category
- Validation of input data
- Ownership checks for editing and deleting news/comments via AOP
- DTO mapping using MapStruct
- In-memory H2 database
- Global exception handling with readable error responses

---

## 🛠 Tech Stack

- Java 17
- Spring Boot 3
- Spring MVC
- Spring Data JPA
- Hibernate
- MapStruct
- Lombok
- Spring Validation
- Spring AOP
- H2 Database
- Maven

---

## ▶ Run the Application

```bash
mvn spring-boot:run

```
## Application will start at:
```
http://localhost:8080
```
## H2 Console
```
http://localhost:8080/h2-console
```
## Connection settings:
```
JDBC URL: jdbc:h2:mem:newsdb  
User: sa  
Password: (empty)  
```
## API Overview
### Users
```
POST /users — create user
GET /users?page=&size= — get all users (pagination)
GET /users/{id} — get user by id
PUT /users/{id} — update user
DELETE /users/{id} — delete user
```
### Categories
```
POST /categories
GET /categories?page=&size=
GET /categories/{id}
PUT /categories/{id}
DELETE /categories/{id}
```
### News
```
POST /news?authorId=&categoryId=
GET /news?page=&size=&authorId=&categoryId=
GET /news/{id}
PUT /news/{id}?authorId=
DELETE /news/{id}?authorId=
```
### Notes:
```
GET /news returns news without comments, but with commentsCount
GET /news/{id} returns a single news with all comments
```
### Comments
```
POST /news/{newsId}/comments?authorId=
GET /news/{newsId}/comments
PUT /comments/{id}?authorId=
DELETE /comments/{id}?authorId= 
```
## Filtering
Filter news by:
```
GET /news?authorId=1  
GET /news?categoryId=2  
GET /news?authorId=1&categoryId=2  
```
## Ownership Check (AOP)
- Only the author of a news can edit or delete it
- Only the author of a comment can edit or delete it
- Implemented via Spring AOP
## Validation
Examples:
```
POST /users
{
}
```
Response:
```
{
  "errors": [
    "username must not be blank"
  ]
}
```
## Project Structure
```
com.example.news
├── aop
├── controller
├── dto
├── exception
├── mapper
├── model
├── repository
├── service
└── specification
```
