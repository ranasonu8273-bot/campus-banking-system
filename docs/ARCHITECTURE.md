# Application architecture
```text
Swing UI (Login / Register / Dashboard)
                 |
                 v
          BankingService
       (validation and rules)
                 |
        +--------+--------+
        |        |        |
      UserDao AccountDao TransactionDao
        +--------+--------+
                 |
                JDBC
                 |
               MySQL
```
UI screens do not execute SQL directly. The service layer coordinates business operations and database transactions; DAO classes isolate SQL access.