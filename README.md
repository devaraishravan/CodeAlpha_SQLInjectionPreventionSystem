# CodeAlpha SQL Injection Prevention System

## Project Title

Detecting Data Leaks Using SQL Injection

## Description

This project is developed as part of the CodeAlpha Java Programming Internship. The system protects user data from SQL Injection attacks by using PreparedStatement, AES encryption, and capability-based access control.

## Features

* SQL Injection Prevention using PreparedStatement
* AES Encryption for secure password storage
* Capability Code Validation
* Secure MySQL Database Integration
* Double-Layer Security Mechanism
* User Registration System

## Technologies Used

* Java
* MySQL
* JDBC
* AES Encryption
* VS Code

## Project Structure

CodeAlpha_SQLInjectionPreventionSystem

* Main.java
* DBConnection.java
* AESUtil.java
* UserService.java
* Screenshots/
* README.md

## Security Layers

### Layer 1: SQL Injection Prevention

PreparedStatement is used to prevent malicious SQL queries from being executed.

### Layer 2: AES Encryption

User passwords are encrypted before being stored in the database.

## Capability Code Mechanism

Only users with a valid capability code (SECURE2026) can register successfully.

## Database Table

users

* id
* username
* password
* capability_code

## Test Cases

### Normal Registration

User registered successfully using a valid capability code.

### SQL Injection Test

Input:
' OR '1'='1

Result:
Stored as normal text and not executed as SQL.

### Invalid Capability Code Test

Input:
WRONGCODE

Result:
Access Denied.

## Outcome

The project successfully prevents SQL Injection attacks, encrypts sensitive user information, and restricts unauthorized access using capability-based validation.

## Internship

CodeAlpha Java Programming Internship
