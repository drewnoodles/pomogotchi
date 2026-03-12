# Pomogatchi

A Java-based virtual pet application.

## Project Structure

```
pomogatchi/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   └── App.java           # Main application class
│   │   └── resources/
│   └── test/
│       └── java/com/example/
│           └── AppTest.java       # Unit tests
├── pom.xml                        # Maven configuration
└── README.md                      # This file
```

## Prerequisites

- Java 11 or higher
- Maven 3.6.0 or higher

## Building

To build the project:

```bash
mvn clean package
```

## Running

To run the application:

```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

Or after building:

```bash
java -jar target/pomogatchi-1.0.0.jar
```

## Testing

To run the tests:

```bash
mvn test
```

## License

This project is licensed under the MIT License.
