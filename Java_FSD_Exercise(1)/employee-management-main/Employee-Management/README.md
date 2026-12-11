# Employee Management System

A simple Employee Management web application built with Java 17, Spring Boot, Spring Data JPA, Thymeleaf and the H2 database.

## Features
- Create an employee
- View all employees
- Update employee details
- Delete an employee
- Form validation for required name, valid/unique email and non-negative salary
- H2 database for local persistence

## Requirements
- Java 17 or later
- Maven 3.6+ (or use the Maven wrapper if you add one)

## Run the application
Open a terminal in this project folder and run:

```bash
mvn spring-boot:run
```

Then open http://localhost:8080 in your browser.

## H2 database console
Open http://localhost:8080/h2-console and use:
- JDBC URL: `jdbc:h2:file:./data/employeedb`
- User Name: `sa`
- Password: leave blank

## GitHub upload
Create an empty GitHub repository named `employee-management`, then run:

```bash
git init
git add .
git commit -m "Initial Employee Management project upload"
git branch -M main
git remote add origin https://github.com/JAYAPRIYAN-hub/employee-management.git
git push -u origin main
```

If Git was already initialized, do not run `git init` again. If `origin` already exists, use `git remote set-url origin https://github.com/JAYAPRIYAN-hub/employee-management.git`.
