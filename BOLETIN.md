# Boletín 3: `@RestControllerAdvice`

Repaso teórico: `03-controlleradvice.md` (apuntes del curso)

## Cómo trabajar

1. Abre esta carpeta como proyecto Maven (Java 25).
2. Edita **solo** [GlobalExceptionHandler.java](src/main/java/com/repaso/controlleradvice/GlobalExceptionHandler.java). El controlador, el servicio y las excepciones ya están hechos.
3. Comprueba tu trabajo:
   ```
   mvn test                          # todos los ejercicios
   mvn test -Dtest=Ejercicio3Test    # solo el ejercicio 3
   ```
4. Un ejercicio está **completo cuando todos los tests de su clase pasan**.

> Al empezar, los tests fallan con un error 500 porque nadie traduce las excepciones. Es lo esperado.

## El dominio

Una API de productos. El servicio lanza excepciones propias y **el controlador no tiene ningún `try/catch`**: tu trabajo es convertir cada excepción en la respuesta HTTP correcta.

| Endpoint | Qué puede salir mal |
|---|---|
| `GET /api/products/{id}` | `ProductNotFoundException` si el id no existe (existen el 1 y el 2) |
| `POST /api/products/{id}/buy?units=N` | `OutOfStockException` si `units` supera el stock |
| `POST /api/products` | Falla la validación del `ProductRequest` |
| `GET /api/products/boom` | Lanza un `IllegalStateException` inesperado |

La entidad `Product` no se expone: la API recibe un `ProductRequest` y devuelve un `ProductResponse`.

Todas las respuestas de error usan el `ErrorResponse` estándar:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Producto no encontrado con id 99",
  "path": "/api/products/99",
  "timestamp": "2026-12-15T10:30:00"
}
```

El método privado `build(status, message, request)` ya construye ese objeto: úsalo. El código de estado de la respuesta se indica con `@ResponseStatus` en cada handler.

---

## Ejercicio 1: `ProductNotFoundException` → 404

Crea un `@ExceptionHandler` para `ProductNotFoundException` que responda `404` con el `ErrorResponse`. El `message` es el de la propia excepción.

Pistas: `@ExceptionHandler(ProductNotFoundException.class)`, parámetros `(ProductNotFoundException ex, HttpServletRequest req)`, `ex.getMessage()`.

---

## Ejercicio 2: `OutOfStockException` → 409

Crea el handler de `OutOfStockException`. Debe responder `409 Conflict` con el `ErrorResponse` y el mensaje de la excepción.

---

## Ejercicio 3: errores de validación → 400 con los mensajes por campo

`POST /api/products` valida el `ProductRequest` con `@Valid`. Crea un handler de `MethodArgumentNotValidException` que responda `400` con el `ErrorResponse`, con `message` `Error de validación` y los mensajes por campo en `errors`:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validación",
  "path": "/api/products",
  "timestamp": "2026-12-15T10:30:00",
  "errors": {
    "name": "El nombre es obligatorio",
    "price": "El precio debe ser positivo"
  }
}
```

Solo deben aparecer los campos que fallan.

Pistas: `ex.getBindingResult().getFieldErrors()`, el constructor de `ErrorResponse` con 6 argumentos (el último es `errors`), y pon `@ResponseStatus(HttpStatus.BAD_REQUEST)` en el handler.

---

## Ejercicio 4: JSON ilegible y tipos incorrectos → 400

Dos handlers, ambos con el `ErrorResponse` y `400 Bad Request`:

| Excepción | Cuándo ocurre | `message` |
|---|---|---|
| `HttpMessageNotReadableException` | JSON mal formado, o un valor de tipo incorrecto en el body (`"price": "caro"`) | `El cuerpo de la petición no es válido` |
| `MethodArgumentTypeMismatchException` | `GET /api/products/abc`, o `?units=muchas` | `El parámetro '<nombre>' tiene un valor no válido` |

Pistas: en la segunda, `ex.getName()` devuelve el nombre del parámetro (`id`, `units`).

---

## Ejercicio 5: handler genérico → 500

Crea un handler de `Exception` como red de seguridad:

- Responde `500 Internal Server Error` con el `ErrorResponse`.
- El `message` es siempre **`Error interno del servidor`**. **No** debe incluir el mensaje de la excepción: el cliente no puede ver detalles internos (en `/boom` la excepción menciona una contraseña).
- Registra la excepción completa en el log con un `Logger` para poder depurarla.

Los tests comprueban además que este handler **no pisa a los demás**: las excepciones de los ejercicios anteriores siguen dando su código (404, 409, 400). Spring elige siempre el handler más específico.

> Cuidado: si haces este ejercicio antes que el 3 y el 4, el handler de `Exception` capturará también las excepciones de validación y de tipos de Spring y las convertirá en 500.
