# UniDB

UniDB is a small Java application for managing university building data using a MySQL database.

The application provides a command-line interface where users can list existing buildings, add new buildings, and delete buildings by their ID. Database access is implemented using JDBC and prepared statements.

The project uses semi-realistic building data based on TU Dortmund University.

## Features

* List all buildings stored in the database
* Add a new building
* Delete a building by ID
* Validate user input for required fields and numeric values
* Connect to a MySQL database using JDBC
* Use prepared statements for database operations

## Technologies

* Java
* MySQL
* JDBC
* MySQL Connector/J

## Project Structure

```text
src/
├── Main.java
├── BuildingDAO.java
├── DatabaseConnection.java
└── lib/
    └── mysql-connector-j-9.4.0.jar
```

* `Main.java` contains the command-line menu and handles user input.
* `BuildingDAO.java` contains the database operations for buildings.
* `DatabaseConnection.java` manages the connection to the MySQL database.

## Setup

Before running the application, configure the database connection in `DatabaseConnection.java`:

```java
private static final String URL  = "your-database-url";
private static final String USER = "your-username";
private static final String PASS = "your-password";
```

The application expects a MySQL database containing a `building` table with information such as the building name, code, street, number of floors, and number of rooms.

## Usage

After starting the application, the following menu is displayed:

```text
1) List  2) Add  3) Delete  0) Exit
```

Choose an option and follow the prompts in the terminal.
