# Maven Lab Submission - Spring Boot CRUD Application

Module: IN2201 Software Engineering

Full Name: Silva.N.H.K

Student Registration Number: 245538K

Group: Update with your group

## Project Summary

This project contains the Part 02 Maven lab submission: a Spring Boot REST API that manages products with create, read, update, and delete operations. The project uses Apache Maven for compiling, testing, packaging, installing, and running the application.

## Task Summary

The implemented task is a layered Product CRUD API. It includes controller, service, repository, and model packages. Products are stored in memory, so the API can be run and tested without extra database setup.

## API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve one product by ID |
| PUT | `/api/products/{id}` | Update an existing product |
| DELETE | `/api/products/{id}` | Delete a product by ID |

## Product JSON Example

```json
{
  "name": "Keyboard",
  "description": "Mechanical keyboard",
  "price": 12500.00,
  "quantity": 8
}
```

## Build and Run Instructions

Run these commands from this `demo` folder:

```bash
mvn clean
mvn compile
mvn test
mvn package
mvn install
mvn spring-boot:run
```

When the application is running, the API is available at:

```text
http://localhost:8080/api/products
```

## CRUD Commands

Create a product:

```powershell
curl.exe -X POST http://localhost:8080/api/products -H "Content-Type: application/json" -d "{\"name\":\"Keyboard\",\"description\":\"Mechanical keyboard\",\"price\":12500.00,\"quantity\":8}"
```

Get all products:

```powershell
curl.exe http://localhost:8080/api/products
```

Get one product:

```powershell
curl.exe http://localhost:8080/api/products/1
```

Update a product:

```powershell
curl.exe -X PUT http://localhost:8080/api/products/1 -H "Content-Type: application/json" -d "{\"name\":\"Keyboard\",\"description\":\"Updated mechanical keyboard\",\"price\":13000.00,\"quantity\":10}"
```

Delete a product:

```powershell
curl.exe -X DELETE http://localhost:8080/api/products/1
```

## Submission Notes

Before final submission, update the group value above and add the public GitHub repository link to the required submission document.
# mavenLabexample
