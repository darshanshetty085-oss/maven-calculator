# Maven Calculator

A small Java calculator built with Maven. It has two methods: `add` and `sub`. JUnit 5 tests check both methods.

## Project structure

| File | Purpose |
| --- | --- |
| `src/main/java/com/mcnz/maven/Calculator.java` | The `add` and `sub` methods, and a `main` method that runs a quick check of `add`. |
| `src/test/java/com/mcnz/maven/CalculatorTest.java` | JUnit 5 tests for `add` and `sub`. |
| `pom.xml` | Maven project file with the JUnit 5 dependency. |

## Requirements

- Java 17 or newer
- Maven 3.9 or newer, or Eclipse with the Maven (m2e) plugin

## Run the tests

```sh
mvn test
```

Maven compiles the code and runs the 2 tests in `CalculatorTest`. A successful run ends with `BUILD SUCCESS`.

## Run the demo

```sh
mvn compile
java -cp target/classes com.mcnz.maven.Calculator
```

The `main` method adds 10 and 5 and prints:

```text
Addition Test passed
```

## Open in Eclipse

Select **File > Import > Maven > Existing Maven Projects**, then select this project folder.
