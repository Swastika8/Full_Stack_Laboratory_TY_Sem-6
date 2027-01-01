# Assignment 01 — Setting Up Development Environment

## Aim

Setting Up Development Environment:

Install JDK, Maven, IDE (e.g., IntelliJ/Eclipse) and a relational database (SQL,PostgreSQL/NoSQL). Create a basic "Hello World" Spring Boot application.

## Objectives

- Set up and verify the Java development toolchain, Maven, an IDE, and a database.
- Create a Maven-based Spring Boot application with a REST endpoint.
- Understand Spring Beans, constructor-based dependency injection, and XML-based bean configuration.

## Development environment

The following tools were installed and verified for this practical.

| Tool | Version / configuration |
| --- | --- |
| Operating system | Windows 11 (64-bit) |
| JDK | Eclipse Temurin 25.0.5.1 LTS |
| Apache Maven | 3.10.3 |
| IDE | IntelliJ IDEA Community Edition 2025.2.4 |
| Spring Boot | 4.2.1 |
| PostgreSQL | 17.10 |
| MySQL | 8.0.45 |
| Git | 2.54.0 |

## Procedure

### 1. Verify the development tools

Install a JDK compatible with the project, set `JAVA_HOME` to the JDK installation directory, and include its `bin` directory in the system PATH. Install Apache Maven and add its `bin` directory to PATH.

Run these commands to check the Java runtime, compiler, Maven and Git:

```powershell
java -version
javac -version
mvn -v
git --version
```

Open the assignment folder in IntelliJ IDEA as a Maven project and select Java 25 as its project SDK.

### 2. Verify the database installation

PostgreSQL 17 and MySQL 8 were already installed on the development machine. Their Windows services were running during verification.

```powershell
Get-Service -Name postgresql-x64-17, MySQL80
```

The basic greeting application does not require database connectivity. The existing databases are available for later laboratory exercises.

### 3. Configure the Spring Boot project

| Property | Value |
| --- | --- |
| Project name | HelloSwastika |
| Group | `com.swastika` |
| Artifact | `helloswastika` |
| Build tool | Maven |
| Packaging | JAR |
| Java | 25 |
| Server port | 8081 |

The `pom.xml` includes Spring Boot Starter Web MVC, Spring Boot DevTools, and Spring Boot Starter Test.

### 4. Implement the greeting application

- `HelloApplication.java` starts the application using `@SpringBootApplication`.
- `GreetingService.java` is a Spring-managed component. It reads the student name from the application configuration using `@Value`.
- `HelloController.java` receives the service through constructor injection and exposes the greeting at `GET /hello`.
- `application.properties` contains the configurable student name and server port.

```properties
spring.application.name=HelloSwastika
app.student-name=Swastika
server.port=8081
```

### 5. Build and run

From the `Assignment-01` directory, run:

```bash
mvn clean package
mvn spring-boot:run
```

Alternatively, open `HelloApplication.java` in IntelliJ IDEA and run its `main()` method.

Visit [http://localhost:8081/hello](http://localhost:8081/hello) in a browser, or use the following command:

```powershell
curl.exe http://localhost:8081/hello
```

**Observed output**

```text
Hello, Swastika!
```

**Spring Boot application running in IntelliJ IDEA**

![Spring Boot startup in IntelliJ IDEA on port 8081](screenshots/intellij-spring-boot.jpg)

**Live browser response at /hello**

![Actual browser response: Hello, Swastika!](screenshots/hello-endpoint.jpg)

### 6. XML-based Spring bean demonstration

The assignment also demonstrates how to register and retrieve a bean using an XML configuration file.

- `src/main/resources/beans.xml` declares a bean with ID `greetingService1`.
- `GreetingService1.java` provides a `greet(String name)` method.
- `MainxmlApplication.java` creates a `ClassPathXmlApplicationContext`, retrieves the bean by ID and type, and calls the method. The try-with-resources block closes the container after use.

Open `MainxmlApplication.java` in IntelliJ and run its `main()` method.

**Console output**

```text
Welcome, Swastika!

Process finished with exit code 0
```

**XML-based bean execution in IntelliJ IDEA**

![MainxmlApplication console displaying Welcome, Swastika! and exit code 0](screenshots/intellij-xml-bean.jpg)

## Project structure

```text
Assignment-01/
├── README.md
├── pom.xml
├── .gitignore
├── screenshots/
│   ├── intellij-spring-boot.jpg
│   ├── hello-endpoint.jpg
│   └── intellij-xml-bean.jpg
└── src/
    ├── main/
    │   ├── java/com/swastika/helloswastika/
    │   │   ├── HelloApplication.java
    │   │   ├── HelloController.java
    │   │   ├── GreetingService.java
    │   │   ├── GreetingService1.java
    │   │   └── MainxmlApplication.java
    │   └── resources/
    │       ├── application.properties
    │       └── beans.xml
    └── test/java/com/swastika/helloswastika/
        └── HelloControllerTest.java
```

## Result

| Verification | Result |
| --- | --- |
| JDK, Maven, IDE and database setup | Verified |
| Maven build | Successful |
| Automated REST integration test | 1 passed, 0 failures |
| GET `/hello` | HTTP 200 OK — Hello, Swastika! |
| XML bean execution | Welcome, Swastika! — exit code 0 |

## Conclusion

The development environment was set up and verified. A basic Spring Boot REST application and a separate XML-based Spring Bean example were successfully built and executed.
