1. what is enum? why did i create for user? when do we need enum?
2. what is entity? how to design an entity

3. what is repository?why do we create it?
Repository is the Data Access Layer in Spring Data JPA. 
It acts as a bridge between the application and the database and provides CRUD operations without writing SQL queries manually.
It reduces boilerplate code, improves maintainability, and allows JPA to automatically generate database operations.

4. How many modules are there in quick-bites?
5. defined properties.
   6. File structure : create diff diff directory under
      src
      └── main
          ├── java
          │   └── com.sudeshna.quickbite
          │       ├── controller
          │       ├── dto
          │       ├── entity
          │       ├── enums
          │       ├── exception
          │       ├── repository
          │       ├── security
          │       ├── service
          │       └── QuickBiteApplication.java
          │
          └── resources
              └── application.properties

7. what is service and controller? why do we need this?


Created the login api

- API : post/login
- Create a DTO file first
- create a service , define the login method
- controller
- 
    