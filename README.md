# SpringBoot_GraphQL

A Spring Boot project demonstrating how to build a GraphQL API in Java. The API enables management of users and orders, leveraging Spring Boot, Spring Data JPA, and GraphQL integration.

## Features

- **User Management**: 
  - Create, update, delete, and query users.
  - Each user has a name, email, mobile number, and associated orders.
- **Order Management**:
  - Create, delete, and query orders.
  - Each order contains an amount, order date, and belongs to a user.
- **GraphQL API**:
  - Query and mutation mappings for all major entities.
  - Exception handling for resource not found scenarios.

## Technologies Used

- Java (Spring Boot)
- Spring Data JPA (Hibernate)
- GraphQL Java & Spring GraphQL
- JUnit (for testing)

## Getting Started

### Prerequisites

- Java 17+
- Maven

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/DipankarSethi3012/SpringBoot_GraphQL.git
   cd SpringBoot_GraphQL
   ```

2. **Configure Database**
   
   This project expects a relational database (e.g., H2 for development, or MySQL/PostgreSQL).  
   Configure your `application.properties` or `application.yml` in `src/main/resources`:

   ```properties
   spring.datasource.url=jdbc:h2:mem:testdb
   spring.datasource.username=sa
   spring.datasource.password=
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Build and Run**

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access GraphQL Playground**
   
   Once running, you can interact with the GraphQL API using a tool like [GraphiQL](https://github.com/graphql/graphiql) or [Altair](https://altairgraphql.dev/), typically at `http://localhost:8080/graphql`.

## Example GraphQL Queries

### Create a User

```graphql
mutation {
  createUser(name: "John Doe", email: "john@example.com", mobileNumber: "1234567890") {
    id
    name
    email
    mobileNumber
  }
}
```

### Get All Users

```graphql
query {
  getUsers {
    id
    name
    email
    mobileNumber
  }
}
```

### Delete a User

```graphql
mutation {
  deleteUser(userId: 1)
}
```

## Project Structure

- `src/main/java/com/example/demo/controller`  
  GraphQL controllers for User and Order entities.
- `src/main/java/com/example/demo/service`  
  Business logic for User and Order management.
- `src/main/java/com/example/demo/repo`  
  Spring Data JPA repositories.
- `src/main/java/com/example/demo/modal`  
  Entity definitions for User and Order.
- `src/main/java/com/example/demo/helper`  
  Custom exception handler.

## Testing

JUnit tests are provided in `src/test/java/com/example/demo/`.

Run all tests:
```bash
mvn test
```

## License

No license specified.

## Author

[DipankarSethi3012](https://github.com/DipankarSethi3012)
