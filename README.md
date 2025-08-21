Banking System Application
==========================
A robust Spring Boot-based banking system API that provides secure and efficient financial transaction handling. This application has been throughly tested and verified through Postman API testing.

 Overview
 =========
A fully functional banking system backend built with Spring Boot, featuring RESTful APIs for managing accounts, transactions, and customer data. The application has been successfully tested and validated through comprehensive Postman testing.

 Verified Features
 =================
Account Management - Create, read, update, and delete bank accounts

Transaction Processing - Secure money transfers between accounts
Deposity Processing -transafer money to account easy and tested 
widraw processing -i have tested widraw clear and confime that it worked well 

RESTful APIs - Clean, well-structured endpoints
===============================================

Spring Boot Auto-configuration - Simplified setup and deployment
------------------------------

Embedded Server - Ready-to-run with Tomcat
---------------

API Testing Verified - All endpoints successfully tested with Postman
--------------------

 Technology Stack
 ----------------
Java 21

.Spring Boot 

.Spring Web MVC (REST API support)

.Spring Data JPA (Database integration)

.Maven (Build tool)

.Database with mysql 

.Postman (API testing verified)

 Prerequisites
 -------------
 
.JDK 17 or higher

.Maven 3.6+

.Postman (for API testing)

.and also mysql for database


 API Testing with Postman
 ========================
The application has been thoroughly tested using Postman. Below are the verified endpoints:

Account Management Endpoints
============================

GET localhost:8080/account/getallaccounts - Retrieve all accounts 
=========================================

[
    {
        "accountNo": 1,
        "account_holder_name": "Ndayishimiye Obed",
        "account_balance": 303001.0
    },
    {
        "accountNo": 2,
        "account_holder_name": "Nkurunziza Salomon",
        "account_balance": 900000.0
    },
    {
        "accountNo": 3,
        "account_holder_name": "Tuyambaze Patrick",
        "account_balance": 777000.0
    },
    {
        "accountNo": 4,
        "account_holder_name": "Cyumba Robert",
        "account_balance": 781000.0
    },
    {
        "accountNo": 5,
        "account_holder_name": "Cyubahiro Herve",
        "account_balance": 540000.0
    },
    {
        "accountNo": 7,
        "account_holder_name": "Rutwe Nohaw",
        "account_balance": 540000.0
    },


GET localhost:8080/account/checkyouraccount/4 - Get account by ID 
=============================================

{
    "accountNo": 4,
    "account_holder_name": "Cyumba Robert",
    "account_balance": 781000.0
}

POST localhost:8080/account/create - Create new account
=================

{
    "accountNo": 5,
    "account_holder_name": "Cyubahiro Herve",
    "account_balance": 540000.0
}

PUT localhost:8080/account/updateaccount/5 - Update account
==========================================

{
    "accountNo": 5,
    "account_holder_name": "Cyubahiro Herve Moses",
    "account_balance": 540000.0
}

Put  localhost:8080/account/deposit/5/250000 - deposit some amount by id
===========================================

{
    "accountNo": 5,
    "account_holder_name": "Cyubahiro Herve",
    "account_balance": 815000.0
}


Put  localhost:8080/account/widraw/5/170000 - widraw some amount by id
===========================================

{
    "accountNo": 5,
    "account_holder_name": "Cyubahiro Herve",
    "account_balance": 495000.0
}

DELETE localhost:8080/account/delete/3 - Delete account 
======================================

--------------------------------------------
: your account have been deleted successful :
--------------------------------------------



 Project Structure
 =================
Banking system
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── api/
│   │           └── banking_system/
│   │               ├── BankingSystemApplication.java
│   │               ├── controller/
│   │               ├── service/
│   │               ├── repository/
│   └── resources/
│       ├── application.properties
│       └── data.sql


The all above was tested successfull and work without any error or interruption

thank !!
