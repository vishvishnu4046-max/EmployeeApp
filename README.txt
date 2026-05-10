===============================================
  Employee Record Insertion - Spring Boot App
===============================================

PREREQUISITES
--------------
- Java 17 or above
- Maven 3.6+
- MySQL 8.0+
- IntelliJ IDEA or Spring Tool Suite (STS)

-----------------------------------------------
STEP 1: Setup MySQL Database
-----------------------------------------------
Open MySQL Workbench or MySQL terminal and run:

    source setup.sql

OR manually run:

    CREATE DATABASE emp_master;
    USE emp_master;
    CREATE TABLE emp (
        empno   INT PRIMARY KEY,
        name    VARCHAR(100),
        address VARCHAR(200)
    );

-----------------------------------------------
STEP 2: Configure Database Password
-----------------------------------------------
Open this file:
    src/main/resources/application.properties

Change this line:
    spring.datasource.password=your_password_here

To your actual MySQL password:
    spring.datasource.password=root   (or whatever your password is)

-----------------------------------------------
STEP 3: Run in IntelliJ IDEA
-----------------------------------------------
1. Open IntelliJ IDEA
2. File > Open > Select EmployeeApp folder
3. Wait for Maven to download dependencies
4. Open: src/main/java/com/example/employee/EmployeeAppApplication.java
5. Right-click > Run 'EmployeeAppApplication'
6. Wait for: "Started EmployeeAppApplication on port 8080"

-----------------------------------------------
STEP 4: Run in Spring Tool Suite (STS)
-----------------------------------------------
1. File > Import > Maven > Existing Maven Projects
2. Browse to EmployeeApp folder > Finish
3. Right-click project > Run As > Spring Boot App

-----------------------------------------------
STEP 5: Open in Browser
-----------------------------------------------
Go to: http://localhost:8080/index.html

Fill in:
  - Employee No : 101
  - Name        : Charan
  - Address     : Kuppam

Click Add -> You will see: "Record Inserted Successfully"

-----------------------------------------------
STEP 6: Verify in MySQL
-----------------------------------------------
Run in MySQL:
    USE emp_master;
    SELECT * FROM emp;

You should see your inserted record.

-----------------------------------------------
PROJECT FLOW
-----------------------------------------------
Browser (index.html)
      |
      | GET /add?empno=101&name=Charan&address=Kuppam
      v
EmpController.addEmployee()
      |
      | empRepository.save(emp)
      v
MySQL --> INSERT INTO emp VALUES (101, 'Charan', 'Kuppam')
      |
      v
Returns: "Record Inserted Successfully"

-----------------------------------------------
FOLDER STRUCTURE
-----------------------------------------------
EmployeeApp/
├── pom.xml
├── setup.sql
├── README.txt
└── src/
    └── main/
        ├── java/
        │   └── com/example/employee/
        │       ├── EmployeeAppApplication.java
        │       ├── entity/
        │       │   └── Emp.java
        │       ├── repository/
        │       │   └── EmpRepository.java
        │       └── controller/
        │           └── EmpController.java
        └── resources/
            ├── application.properties
            └── static/
                └── index.html
