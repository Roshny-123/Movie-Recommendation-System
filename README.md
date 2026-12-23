# Movie Recommendation System

A Java Swing desktop application that recommends movies based on the genre and language selected by the user. Movie information is retrieved from an Oracle Database using JDBC.

## Technologies Used

- Java
- Java Swing (GUI)
- JDBC
- Oracle Database
- Oracle JDBC Driver (`ojdbc17.jar`)

## Features

- Select a movie genre: Sci-Fi, Comedy, Thriller, Drama, Romance, or Action.
- Select a language: English, Hindi, Malayalam, or Kannada.
- Retrieve matching movies from the Oracle `movies` table.
- Display each matching movie's title and rating.
- Show a message when no matching movies are found.

## Project Files

- `MovieRecommendationGUI.java` — desktop user interface and recommendation query.
- `DatabaseConnection.java` — standalone database connection test.
- `MovieDAO.java` — standalone program that displays records from the `movies` table.
- `database.sql` — table creation script.

## Database Setup

1. Install and start Oracle Database.
2. Create or use an Oracle database user.
3. Connect to Oracle using that user.
4. Run the SQL statements in `database.sql`.
5. Add movie records to the `movies` table. The application can only recommend records that exist in this table.

The Java source files contain placeholder credentials. Replace `YOUR_ORACLE_USERNAME` and `YOUR_ORACLE_PASSWORD` in the three Java files with your own local Oracle credentials before running the application. Do not commit real credentials to GitHub.

The JDBC URL currently used by the project is:

`jdbc:oracle:thin:@localhost:1521/orcl`

Change it if your Oracle host, port, or service name is different.

## Configure the JDBC Driver

Download the Oracle JDBC driver compatible with your Java version from Oracle's official JDBC download page. Place the driver JAR (for example, `ojdbc17.jar`) in the project folder. The JAR is intentionally not included in this repository.

## Compile and Run on Windows

Open Command Prompt in the project folder. Make sure the JDBC driver JAR is in the same folder, then run:

```cmd
javac -cp ".;ojdbc17.jar" *.java
java -cp ".;ojdbc17.jar" MovieRecommendationGUI
```

To test the database connection separately:

```cmd
java -cp ".;ojdbc17.jar" DatabaseConnection
```

To display all records from the `movies` table:

```cmd
java -cp ".;ojdbc17.jar" MovieDAO
```

## Database Table

The application expects a table named `movies` with these columns:

- `movie_id`
- `title`
- `genre`
- `language`
- `rating`

## Notes

- This is an academic desktop application, not a hosted web application.
- The Oracle database must be running locally (or the JDBC URL must be updated) for the application to retrieve recommendations.
- Never upload database passwords, private connection details, compiled `.class` files, or local driver JARs to a public repository.
