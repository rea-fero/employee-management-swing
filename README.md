# Employee Management System

A desktop application for managing employee records, built with **Java Swing** and styled with **FlatLaf**.

## Features

- Admin login with username (admin) and password (admin123)
- **Add** employees (ID, name, birth date, email, address, phone, salary, education level)
- **View** all employees in a table, **search** by ID and **update** records
- **Remove** employees by ID, with a confirmation dialog
- Input validation (required fields, email, phone number, duplicate ID)
- Data saved in a local file (`staff.dat`)

## Tech Stack

- Java (Swing)
- FlatLaf 3.5.4 (modern look and feel)

## Project Structure

```
src/
├── AppLauncher.java       Entry point
├── LoginWindow.java       Admin login
├── MainMenuWindow.java    Main menu (Add, View, Remove)
├── StaffFormWindow.java   Add / update form
├── StaffTableWindow.java  Employee table with search
├── Staff.java             Employee model
├── StaffRepository.java   File storage (read, add, update, remove)
└── AppIcon.java           Icon helper
lib/                       FlatLaf jar
resources/images/          Icons and logo
```

## How to Run

Requires **JDK 17+**. Run from the project root folder.

**Windows:**

```cmd
cd employee-management-swing
javac -cp lib\flatlaf-3.5.4.jar -d bin src\*.java
java -cp "bin;lib\flatlaf-3.5.4.jar" AppLauncher
```

**macOS / Linux:**

```bash
javac -cp lib/flatlaf-3.5.4.jar -d bin src/*.java
java -cp "bin:lib/flatlaf-3.5.4.jar" AppLauncher
```

## Credits

[FlatLaf](https://github.com/JFormDesigner/FlatLaf) (Apache License 2.0). Icons from [Icons8](https://icons8.com).
