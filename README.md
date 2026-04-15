# Person Management Application (Database Version)
----------------------------------------------------------
## 1)Description
This is a simple Spring Boot MVC web application.
The application allows the user to view a list of persons, and add a new person using a form
In this version, the data is stored in a MySQL database hosted on Railway.
-------------------------------------------------------------
## 2)Technologies Used:
- Java
- Spring Boot
- Spring MVC
- Thymeleaf
- Maven
- Spring Data JPA
- Hibernate
- MySQL (Railway)
-------------------------------------------------------------
## 3)Features
- display persons in a table
- add a new person using a form
- store data in a real database
- use MVC architecture
- use JPA and Hibernate for database operations
-------------------------------------------------------------
## 4)Project Structure
- Controller:handles user requests  
- Service:contains business logic  
- Repository:handles database operations  
- Model:represents the Person object  
- View:HTML pages using Thymeleaf  
-------------------------------------------------------------
## 5)Concepts Applied
- Dependency Injection (DI)
- Inversion of Control (IoC)
- Spring Beans
- MVC Pattern
- JPA and Hibernate
- Repository Pattern
-------------------------------------------------------------
## 6)Database
MySQL database is used for storing data and it's hosted on Railway.
The Person class is mapped to a database table using JPA annotations.
-------------------------------------------------------------
## 7)Environment Variables
In this project I used environment variables to store the database configuration.
Before running the project, you need to define DB_URL, DB_USERNAME, DB_PASSWORD
Example:
DB_URL=jdbc:mysql://trolley.proxy.rlwy.net:26419/railway
DB_USERNAME=root
DB_PASSWORD=your_own_password
The environment variables are not included in the project for security reasons.
-------------------------------------------------------------
## 8)How to Run
1. Open the project in NetBeans  
2. Make sure the environment variables are set  
3. Run the main class  
4. Open the browser and go to:  
http://localhost:8082/persons  
http://localhost:8082/addperson  
-------------------------------------------------------------
## 9)Simple Run
Persons List: (screenshots/persons.png)
Add Person Form: (screenshots/add-person.png)
After Adding a Person: (screenshots/after_add.png)
-------------------------------------------------------------
## 10)Future Improvements
- add update and delete features  
- add validation  
- deploy the application online  
- add authentication and authorization  
-------------------------------------------------------------
