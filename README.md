# SOA Food Delivery Project

Course: SOA PROGRAMMING AND MICROSERVICES
Academic Year: 2026-27
Course Code: 24SDCS03

## Services
1. Restaurant Service - port 8081
2. Order Service - port 8082

Both are independent Spring Boot REST services using mock/in-memory data.

## Requirements
- JDK 17+
- VS Code
- Maven installed and available as `mvn` (or use the Spring Boot Dashboard extension)

## Run in VS Code
Open the `SOA-FoodDelivery-Project` folder.

Terminal 1:
```cmd
cd restaurant-service
mvn spring-boot:run
```

Terminal 2:
```cmd
cd order-service
mvn spring-boot:run
```

## Test Restaurant Service
GET `http://localhost:8081/restaurants`

## Test Order Service
POST `http://localhost:8082/orders`
Content-Type: application/json

```json
{
  "userId": 101,
  "restaurantId": 1,
  "items": ["Veg Biryani", "Paneer Tikka"]
}
```

## SOA Components
- Service: independent functional unit.
- Contract: JSON communication format.
- Endpoint: access point for a service.

No database, Eureka, API Gateway, or frontend is required for this assignment.
