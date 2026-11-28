# Manual test plan
| ID | Test | Expected result |
|---|---|---|
| T01 | Register valid user | User and account created |
| T02 | Register duplicate email | Duplicate rejected |
| T03 | Wrong password | Login rejected |
| T04 | Deposit | Balance and ledger increase |
| T05 | Withdraw above balance | Rejected, balance unchanged |
| T06 | Valid withdrawal | Balance and ledger update |
| T07 | Transfer to second account | Both balances update; paired ledger rows |
| T08 | Unknown destination | Rejected; no change |
| T09 | Refresh | Current balance/history displayed |
| T10 | MySQL unavailable | Helpful connection error |
Run each test with dummy accounts and record the actual result before review.