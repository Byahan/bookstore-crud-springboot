# Bookstore CRUD API (Spring Boot + MySQL)

## Tujuan Aplikasi
Aplikasi REST API sederhana untuk mengelola data Book (Create, Read, Update, Delete) menggunakan Spring Boot dan database MySQL dengan layered architecture.

## Struktur Folder Project
- controller: menerima HTTP request dan mengembalikan response
- service: business logic dan alur proses
- repository: akses data ke database via JPA
- entity: representasi tabel database
- dto: request/response model + validasi input
- exception: error handling global

## Entity: Book
Atribut:
- id (PK)
- title (required)
- author (required)
- isbn (required, unique)
- price (required, >= 0)
- stock (required, >= 0)
- publishedDate (optional)

## Alur API
Postman → Controller → Service → Repository → MySQL Database

## Endpoint CRUD
- POST   /api/books
- GET    /api/books
- GET    /api/books/{id}
- PUT    /api/books/{id}
- DELETE /api/books/{id}

## Contoh Request & Response (Postman)

### Create Book
POST /api/books
```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "price": 250000.00,
  "stock": 10,
  "publishedDate": "2008-08-01"
}

Response 201
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "price": 250000.00,
  "stock": 10,
  "publishedDate": "2008-08-01"
}

Error validasi 400
{
  "timestamp": "2025-12-27T00:00:00Z",
  "status": 400,
  "error": "VALIDATION_ERROR",
  "message": "Input validation failed",
  "path": "/api/books",
  "fieldErrors": {
    "title": "must not be blank"
  }
}