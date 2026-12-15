# Banking Management System

A learning project built with Java 17, Spring Boot, Spring Data JPA/Hibernate and MySQL.

## Features
- Create and view bank accounts
- Deposit and withdraw funds
- Transfer funds between accounts
- View account transaction history
- Transactional service methods and basic validation/error handling

## Database setup
1. Install Java 17+, Maven and MySQL.
2. Create a MySQL user/database, or allow the configured user to create `banking_db`.
3. Edit `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD`.
4. Run: `mvn spring-boot:run`

## API examples
Base URL: `http://localhost:8080/api`

Create account:
```json
POST /accounts
{"accountHolderName":"Asha Patil","accountNumber":"100001","openingBalance":5000.00,"accountType":"SAVINGS"}
```
Deposit / withdraw:
```json
POST /accounts/100001/deposit
{"amount":500.00}
```
Transfer:
```json
POST /transfers
{"fromAccount":"100001","toAccount":"100002","amount":250.00}
```
Other endpoints:
- `GET /accounts`
- `GET /accounts/{number}`
- `GET /accounts/{number}/transactions`

## Important
This is an educational demo, not production banking software. It does not implement authentication, authorization, audit-grade controls, idempotency, fraud checks, or production-grade concurrency/locking. Do not use real customer data or claim a verified transaction throughput without load testing.
