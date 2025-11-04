Banking System - Spring Boot + Hibernate (JPA)
==============================================

This is a simple demo project demonstrating transaction management using Spring's @Transactional
annotation and Hibernate (via Spring Data JPA).

Features:
 - Account and TransactionRecord entities
 - BankingService.transferMoney(...) method annotated with @Transactional
 - H2 in-memory database for easy testing
 - REST endpoint: POST /api/bank/transfer?from=ACC1001&to=ACC1002&amount=100

To run:
 1. Ensure JDK 17+ and Maven are installed.
 2. mvn spring-boot:run
 3. Use the REST endpoint to perform transfers. H2 console is available at /h2-console

Notes:
 - This project is intentionally minimal and educational. In production, add proper validation,
   error handling, logging, authentication, and persistence settings.
