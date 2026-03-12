# Pomogatchi - Java Workspace Instructions

## Project Overview
A Java-based virtual pet application using Maven for build management.

## Development Setup

- Java 21 LTS or higher
- Maven 3.6.0 or higher
- VS Code with Java extensions

## Building and Running

Build the project:
```bash
mvn clean package
```

Run the application:
```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

Run tests:
```bash
mvn test
```

## Project Structure

- `src/main/java/com/example/` - Main application code
- `src/test/java/com/example/` - Test code
- `src/main/resources/` - Application resources
- `pom.xml` - Maven configuration file
