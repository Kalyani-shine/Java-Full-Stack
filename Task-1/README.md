# Console-Based Student Management System (Task 1)

A modular Core Java console application built for the Java Full Stack Internship. It allows users to manage student records with persistent file storage, input validation, and custom exception handling.

## Features
- **Add Student:** Register new students with unique ID validation.
- **Display All Students:** View all stored student records in a formatted console table.
- **Search Student:** Find student details quickly by ID.
- **Update Student:** Modify an existing student's name, age, or course.
- **Delete Student:** Remove a student record by ID.
- **Persistent File Storage:** Automatically loads and saves records in `data/students.txt`.
- **Input Validation & Exception Handling:** Prevents crashes from invalid inputs and handles missing IDs cleanly with `StudentNotFoundException`.

## Technologies Used
- **Java:** JDK 21
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git & GitHub

## Folder Structure
```text
Java-Full-Stack/
└── Task-1/
    ├── data/
    │   └── students.txt
    ├── screenshots/
    │   ├── menu.png
    │   └── output.png
    ├── src/
    │   └── main/
    │       └── java/
    │           ├── exception/StudentNotFoundException.java
    │           ├── main/Main.java
    │           ├── model/Student.java
    │           ├── repository/StudentRepository.java
    │           ├── service/StudentService.java
    │           └── util/InputValidator.java
    ├── .gitignore
    ├── pom.xml
    └── README.md
```
## Installation & Run Instructions
1. **Prerequisites:** Ensure **Java JDK 21** and **Maven** are installed on your system.
2. **Clone the repository:**
   ```bash
   git clone https://github.com/Kalyani-shine/Java-Full-Stack.git
   cd Java-Full-Stack/Task-1
   ```
3. **Compile and run using Maven (or open in IntelliJ IDEA):**
   ```bash
   mvn compile
   mvn exec:java -Dexec.mainClass="main.Main"
   ```
## Output Screenshots
![Console Menu](screenshots/menu.png)
![Student Records Output](screenshots/output.png)

## Future Enhancements
- Connect to a MySQL/PostgreSQL database using JDBC or Spring Data JPA.
- Add sorting and filtering options (by course or name).
- Build a REST API and web frontend using Spring Boot and React.
