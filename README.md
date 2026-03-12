## How to run the application
1. Clone the repository to your local machine.
2. Run the application using your preferred IDE (e.g., IntelliJ IDEA, Eclipse) or from the terminal using the command:
   `./mvnw spring-boot:run`
3. The application will start on port `8080`.
4. (Optional) The H2 database console is available at `http://localhost:8080/h2-console`. user: cloudfide, password: password, url: jdbc:h2:mem:cloudfide-db.

## To test endpoints
You can use `.http` file. `./http-tests/product-request.htpp`

## API Endpoints

The base URL is `http://localhost:8080`.

### Products
* **`GET /products`**
  Retrieves a list of all products available in the database.

* **`POST /products`**
  Creates a new product. Expects a JSON payload containing `productName`, `producerName`, and a dynamic `attributes` object (e.g., color, price, isSmartDevice).

* **`PUT /products/{uuid}`**
  Updates an existing product by its unique identifier (UUID). Expects a complete JSON payload with the updated product details.

* **`DELETE /products/{uuid}`**
  Deletes a product from the database based on the provided UUID.

* **`GET /products/search`**
  Searches and filters products based on specific color (e.g., `?color=black`).

### Producers
* **`GET /producers`**
  Retrieves a list of all producers stored in the database.

---
### Payload Example (POST / PUT)
When creating or updating a product, use the following JSON structure:
```json
{
  "productName": "Super TV",
  "producerName": "Jacobs and Sons",
  "attributes": {
    "color": "black",
    "isSmartDevice": true,
    "price": 2999.99
  }
}