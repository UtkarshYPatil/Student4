# Student 4 - FSD-II Practical Exam

## Program 1 (E04): Student Marks and Grade Calculator Using JSP

Folder: `Student4_P1`

Create a JSP application that accepts a student's name, roll number and marks in five subjects. Calculate total marks, percentage and grade using a clearly stated grading scale. Display the subject-wise marks and result in a formatted page. Validate missing, non-numeric and out-of-range marks, and show a useful error message instead of a server error.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

## Program 2 (H03): Employee Management System Using JDBC DAO and Batch Processing

Folder: `Student4_P2`

Develop a console-based Employee Management System using Java, JDBC, MySQL and the DAO pattern. Create Employee model and EmployeeDAO classes with add, list, find-by-ID, update and delete methods. Provide a menu-driven interface and an option to insert multiple employees using addBatch() and executeBatch(). Use PreparedStatement, validate data, handle missing employees, and keep SQL statements inside the DAO layer.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
