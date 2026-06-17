Library Management System - Java Swing + MySQL

Project scope:
This project manages books, members, and book issue/return records.

Files:
Main.java                  - Starts the application.
LibraryManagementApp.java  - Main Swing GUI.
DatabaseConnection.java    - MySQL connection and automatic table setup.
Book.java                  - Book model class.
Member.java                - Member model class.
LibraryTransaction.java    - Transaction model class.
BookDAO.java               - CRUD database code for books.
MemberDAO.java             - CRUD database code for members.
TransactionDAO.java        - Issue and return database code.
database.sql               - SQL script for database and sample data.
pom.xml                    - Maven file with MySQL connector dependency.

Database:
Database name: library_db (the database provided is not opening hence created my own database)
Tables: books, members, transactions

Important:
Open DatabaseConnection.java and check these values:
USERNAME = "root"
PASSWORD = ""

If your MySQL password is different, change PASSWORD before running.

How to run with Maven:
1. Install MySQL and start the MySQL server.
2. Install Maven if it is not installed.
3. Open terminal in this folder:
   C:\Users\DELL\OneDrive\Desktop\java
4. Run:
   mvn compile
   mvn exec:java

How to run without Maven:
1. Keep mysql-connector-j-9.3.0.jar in this same folder.
2. Compile:
   javac *.java
3. Run:
   java -cp ".;mysql-connector-j-9.3.0.jar" Main

Features:
1. Add, update, delete, search, and sort books.
2. Add, update, delete, search, and sort members.
3. Issue books to members.
4. Return issued books.
5. Automatically updates available book copies.
6. Uses input validation and error messages.
7. Creates database tables automatically when the app starts.

Dataset:
Dataset name: Library Books & Users
Dataset source: Kaggle / Synthetic data
Sample records are included in database.sql and also inserted automatically by the program.
