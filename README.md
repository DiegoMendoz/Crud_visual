# 🛒 API de Productos – Spring Boot + MySQL

Esta es una **API REST** para la gestión de productos, desarrollada con **Java 17** y **Spring Boot 3**.  
Incluye CRUD completo, paginación, búsqueda, validación, auditoría, manejo elegante de errores  
y documentación interactiva mediante **Swagger UI**.

---

## 🚀 Tecnologías utilizadas

| Tecnología | Descripción |
|----------|-------------|
| Java 17 | Lenguaje principal |
| Spring Boot 3 | Framework backend |
| Spring Web | Endpoints REST |
| Spring Data JPA | ORM y consultas |
| Hibernate | Implementación JPA |
| MySQL | Base de datos |
| Swagger / springdoc-openapi | Documentación de API |
| Maven | Gestión de dependencias |

---

## 📌 Funcionalidades principales

✅ Crear nuevos productos  
✅ Consultar un producto por ID  
✅ Listar productos con:
- Paginación → `page`, `size`
- Ordenamiento → `sort=campo,asc|desc`
- Búsqueda por coincidencia de nombre → `q=texto`  
✅ Actualizar totalmente (PUT)  
✅ Actualizar parcialmente (PATCH)  
✅ Eliminar producto  
✅ Auditoría: `creadoEn`, `actualizadoEn`  
✅ Manejo de errores claros (`404`, `400`, `409`, etc.)

---

▶️ Ejecución del proyecto
Desde IDE (NetBeans / IntelliJ / VSCode)

Ejecuta:

DiegoApplication

Desde consola:
mvn clean spring-boot:run

📚 Documentación Swagger (interfaz gráfica)
Recurso	URL
Swagger UI	http://localhost:8081/swagger-ui/index.html

Documentación JSON	http://localhost:8081/v3/api-docs
🧪 Ejemplos CRUD
1. Crear Producto (POST)
POST /api/productos

{
  "nombre": "Teclado Mecánico",
  "precio": 29.99,
  "stock": 30,
  "activo": true
}

2. Listar Productos (GET)
GET /api/productos?page=0&size=5&sort=nombre,asc


Respuesta:

{
  "content": [
    {
      "id": 1,
      "nombre": "Café en Grano",
      "precio": 3.50,
      "stock": 50,
      "activo": true
    }
  ],
  "page": 0,
  "size": 5,
  "totalElements": 6,
  "totalPages": 2
}

3. Buscar por nombre
GET /api/productos?q=cafe

4. Actualizar (PUT)
PUT /api/productos/1

{
  "nombre": "Café Premium",
  "precio": 4.20,
  "stock": 60,
  "activo": true
}

5. Actualización parcial (PATCH)
PATCH /api/productos/1

{
  "stock": 80
}

6. Eliminar
DELETE /api/productos/1

💻 Ejemplos cURL

Crear

curl -X POST http://localhost:8081/api/productos \
-H "Content-Type: application/json" \
-d '{"nombre":"Mouse","precio":12.5,"stock":40,"activo":true}'


Actualizar

curl -X PUT http://localhost:8081/api/productos/1 \
-H "Content-Type: application/json" \
-d '{"nombre":"Mouse Gamer","precio":15.0,"stock":35,"activo":true}'


Eliminar

curl -X DELETE http://localhost:8081/api/productos/1

⚠️ Manejo de errores
Código	Motivo
400	Datos inválidos
404	No encontrado
500	Error interno

Ejemplo:

{
  "error": "VALIDATION_ERROR",
  "fields": {
    "nombre": "El nombre no puede estar vacío"
  }
}

screenshots
<img width="1601" height="908" alt="image" src="https://github.com/user-attachments/assets/9f9455b0-7178-4b19-80fe-5c02b4bb8658" />


