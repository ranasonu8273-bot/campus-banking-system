# Campus Banking System

Java Swing desktop banking prototype using Java 17, JDBC, MySQL 8+ and Maven.

## Features
- Customer registration and sign-in
- Savings and Current demo accounts
- Dashboard with balance and account details
- Deposit, withdrawal and inter-account transfer
- Recent transaction history
- Prepared statements, relational constraints and JDBC transactions

## Requirements
JDK 17+, MySQL 8+, Maven 3.8+.

## Setup
1. Run `database/schema.sql` in MySQL Workbench or with `mysql -u root -p < database/schema.sql`.
2. Set `CAMPUS_DB_USER`, `CAMPUS_DB_PASSWORD`, and optionally `CAMPUS_DB_URL`. Defaults in Database.java are for local coursework only.
3. Build: `mvn clean compile`
4. Run: `mvn exec:java`
5. Register two demo accounts to test transfers.

## Project structure
```
src/main/java/com/campusbank/
  Main.java
  db/Database.java
  model/Account.java, TransactionRecord.java
  dao/UserDao.java, AccountDao.java, TransactionDao.java
  service/BankingService.java
  ui/Ui.java, LoginFrame.java, RegisterFrame.java, DashboardFrame.java
database/schema.sql
docs/ARCHITECTURE.md
docs/TESTING.md
pom.xml
```

## Database design
- users 1-to-many accounts
- accounts 1-to-many transactions
- Primary and foreign keys enforce relationships; DECIMAL(14,2) stores currency; CHECK constraints reject invalid values.

## Testing
Follow docs/TESTING.md. Test duplicate registration, invalid login, deposit, withdrawal, insufficient funds, transfers and database failure.

## Academic limitations and security
This is a classroom demonstration, not a production banking application. Use dummy data only, never real funds. The included salted SHA-256 password demonstration is not a production password-hashing scheme; replace it with Argon2id, bcrypt or PBKDF2 and obtain a security review before any real deployment. Do not commit real credentials.

## Team
Sonu Chaudhary • Deepanshu • Pawan Kumar • Bhavya Rathore

## Review 2 rubric alignment
- Code quality: layered packages, OOP, prepared statements and exception handling.
- Database: relational tables, primary/foreign keys, checks and index.
- UI/UX: Swing forms, dashboard hierarchy, action buttons and transaction table.
- Extra effort: fund transfer, paired ledger entries, row locking and rollback.

This is the Java GUI Swing edition; Servlet implementation belongs to a separate Java Web rubric unless your instructor specifically requires both.