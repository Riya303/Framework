# My Maven Project

This is a simple Maven project that demonstrates the basic structure and functionality of a Java application.

## Project Structure

```
my-maven-project
├── src
│   ├── main
│   │   ├── java
│   │   │   └── App.java
│   │   └── resources
│   └── test
│       ├── java
│       │   └── AppTest.java
│       └── resources
├── pom.xml
└── README.md
```

## Description

- **App.java**: This is the main application class that contains the entry point of the application.
- **AppTest.java**: This file contains the test cases for the application to ensure its functionality.
- **pom.xml**: The Project Object Model file that manages project dependencies and build configurations.

## How to Build and Run

1. Ensure you have Maven installed on your machine.
2. Navigate to the project directory.
3. Run the following command to build the project:

   ```
   mvn clean install
   ```

4. To run the application, use the command:

   ```
   mvn exec:java -Dexec.mainClass="App"
   ```

## Running Tests

To run the tests, execute the following command:

```
mvn test
```

## License

This project is licensed under the MIT License.