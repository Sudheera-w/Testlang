# TestLang++ (Java) – Backend API Testing DSL

This project implements **TestLang++**, a small domain-specific language (DSL) for HTTP API testing.  
The DSL is compiled in[testlangbend](../testlangbend)to runnable **JUnit 5 tests** that use Java 11+ `HttpClient`.

This was built using **JFlex** (lexer) and **CUP** (parser), and generates a single `GeneratedTests.java` file from `.test` input files.

---

## Objective
- Write HTTP tests in `.test` files using TestLang++ syntax.
- Parse them into an **AST** using JFlex + CUP.
- Generate idiomatic **JUnit 5 tests** that use `HttpClient`.
- Run the generated tests against a backend (Spring Boot demo provided).

---

## Project Structure
- src/ → Java source files (Main, Lexer, parser.cup, AST classes, CodeGenerator) 
- tests/ → Example .test DSL input files 
- output/ → Generated JUnit test class (GeneratedTests.java) 
- out/ → Compiled .class files


---

## Prerequisites
- Java 11 or higher
- [JFlex 1.9.1](https://jflex.de/)
- [CUP 11b](http://www2.cs.tum.edu/projects/cup/)
- JUnit 5 (standalone console JAR provided)
- Provided Spring Boot backend (`testlang-demo`)

---

## Running the Backend
1. Navigate to the provided Spring Boot demo project.
2. Build and run:
   ```bash
   mvn clean package
   java -jar target/demo-0.0.1-SNAPSHOT.jar

The backend will start at: http://localhost:8080

Endpoints available:

+ POST /api/login
+ GET /api/users/{id}
+ PUT /api/users/{id}

## Build & Run Instructions

### 1. Clean previous generated files
   ```bash
   
   del parser.java
   del sym.java
   del src\Lexer.java
   del output\GeneratedTests.java
   del /S *.class
```

### 2. Generate parser
   ```bash
   
java -jar java-cup-11b.jar -parser parser -symbols sym -destdir src src\parser.cup
```

### 3. Generate lexer
   ```bash
   
java -cp "jflex-1.9.1.jar;java-cup-11b.jar" jflex.Main src\lexer.flex
```

### 3. Compile source files
   ```bash
   
javac -cp "java-cup-11b-runtime.jar;src" -d out src\*.java src\AST\*.java
```

### 4. Parse a .test file and generate JUnit tests
   ```bash
   
java -cp "out;java-cup-11b-runtime.jar" Main tests\example.test
```

### 5. Compile the generated JUnit test class
   ```bash
   
javac -cp .;java-cup-11b-runtime.jar;junit-jupiter-api-5.11.0.jar;junit-jupiter-engine-5.11.0.jar;junit-platform-console-standalone-1.11.0.jar output\GeneratedTests.java
```

### 6. Run the JUnit tests
   ```bash
   
java -jar junit-platform-console-standalone-1.11.0.jar --class-path output --select-class GeneratedTests
```

## Troubleshooting

- **Cannot find symbol `sym`** → Ensure you ran CUP (`parser.cup`) before JFlex.
- **Parser not found** → CUP output must be in `src\` (`-destdir src`).
- **JUnit not running** → Ensure you compiled `GeneratedTests.java` with JUnit jars on the classpath.
- **Connection refused** → Start the Spring Boot backend on [http://localhost:8080](http://localhost:8080)

