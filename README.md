# Canteen Bill – Spring Boot Java Program

## Aim
Write a Java program to calculate a canteen bill, intentionally introduce selected code-quality issues, and analyse the project using SonarQube.

## Requirements
- JDK 17 or later
- Maven (or use the Maven wrapper supplied by your IDE)
- Internet connection for downloading Maven dependencies
- SonarQube Cloud account if using cloud analysis

## Run in IntelliJ IDEA / Spring Tool Suite / VS Code
1. Extract this ZIP file.
2. Open the extracted `CanteenBill-SonarQube` folder as a Maven project.
3. Wait for Maven dependencies to download.
4. Run `CanteenBillApplication.java`.

## Run from terminal
From the project folder:

```bash
mvn spring-boot:run
```

Alternatively:

```bash
mvn clean package
java -jar target/canteen-bill-1.0.0.jar
```

## Expected bill output
The Spring Boot startup log will appear first. The program then prints:

```text
========== CANTEEN BILL ==========
Burger (2): Rs. 100.0
Juice (3): Rs. 90.0
Pizza (1): Rs. 120.0
----------------------------------
Total Amount: Rs. 310.0
Thank You!
Thank You!
==================================
```

## Intentional code-quality issues
1. Weak variable names: `a`, `b`, `c`, `x`, `y`, `z`.
2. Unused variable: `unused`.
3. Repeated output statement: `Thank You!` is printed twice.
4. Hard-coded values / magic numbers: quantities and prices are directly written in the code.
5. Low modularity: calculation and printing are all inside `main()`.

Important: These are intentional review observations. A SonarQube profile may detect some but not necessarily all of them. Record only the findings actually displayed by your SonarQube analysis; do not report manual observations as automatically detected findings.

## SonarQube Cloud analysis
1. Push this project to a GitHub repository.
2. Import the repository into https://sonarcloud.io/.
3. Set the project key and organization in `pom.xml` by replacing the two `REPLACE_WITH_...` values.
4. Create a SonarQube Cloud token.
5. From the project folder, run:

```bash
mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.token=YOUR_TOKEN
```

Keep your token private. Do not commit it to GitHub. Replace `YOUR_TOKEN` in the command with your actual token only in your local terminal.

## Lab record result
The canteen billing application was executed and its source code was prepared for static analysis using SonarQube. Selected code-quality weaknesses were intentionally introduced and can be reviewed against the issues reported by the analyser.
