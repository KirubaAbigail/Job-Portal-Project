# Java Job Portal

A small desktop Job Portal Management System built with **Java Swing**, **JDBC** and **MySQL**.

## Features

- View and search job vacancies by title, company or location.
- Add a job vacancy.
- Apply for a selected vacancy.
- Store vacancies and applications in a MySQL database.
- Uses `PreparedStatement` for database operations.

## Technology stack

- Java 17+
- Java Swing (desktop UI)
- JDBC
- MySQL 8+
- Maven

## Project structure

```text
java-job-portal/
├── database/
│   └── schema.sql
├── src/main/java/com/kiruba/jobportal/
│   ├── DBConnection.java
│   ├── Job.java
│   ├── JobDAO.java
│   ├── JobPortalFrame.java
│   └── Main.java
├── pom.xml
└── README.md
```

## Setup and run

1. Install JDK 17 or later, Maven and MySQL 8 or later.
2. Start the MySQL server.
3. Open MySQL Workbench or a MySQL terminal and execute `database/schema.sql`.
4. Open `src/main/java/com/kiruba/jobportal/DBConnection.java`.
5. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Keep your real password private; never commit it to GitHub.
6. From the project root, run:

   ```bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass="com.kiruba.jobportal.Main"
   ```

   If the `exec:java` goal is unavailable in your Maven setup, run `com.kiruba.jobportal.Main` from your IDE after Maven has downloaded the MySQL Connector/J dependency.

## Notes

- This is an educational starter project, not a production-ready recruitment platform.
- The Add Job feature is intentionally open for demonstration; a real application should add authentication and role-based access.
- Validate inputs and add stronger security, tests and configuration management before using it beyond a learning/demo environment.
- Do not upload database passwords, personal data or real applicant records.

## Before publishing

Run the project yourself, test searching, adding a vacancy and applying for a job. Update this README with screenshots and explain which parts you personally changed or implemented. Only describe it as your own work to the extent that you have actually understood, tested and customized it.
