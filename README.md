🏦 Secure Banking Web Application — Spring Boot

A secure banking web application built using Spring Boot, Spring Security, and Thymeleaf that demonstrates authenticated access and a protected dashboard. This project showcases secure login, MVC architecture, and production-style project structure suitable for academic and resume use.

🚀 Features

🔐 Secure login with Spring Security

👤 Authenticated user dashboard

🧱 Spring Boot MVC architecture

🎨 Thymeleaf server-side templates

⚙️ Java-based security configuration

🔑 In-memory user authentication

📦 Maven project structure

🖥 Runs locally with embedded Tomcat

🛠 Tech Stack

Java 17+

Spring Boot 3.x

Spring Security

Spring MVC

Thymeleaf

Maven

Embedded Tomcat

📁 Project Structure
securebank
├── pom.xml
└── src/main
    ├── java/com/example/securebank
    │   ├── SecurebankApplication.java
    │   ├── SecurityConfig.java
    │   └── BankController.java
    └── resources
        ├── application.properties
        └── templates
            └── dashboard.html

⚙️ Setup & Run Locally
1️⃣ Clone Repository
git clone https://github.com/GokulReddy28/banking-app.git
cd banking-app

2️⃣ Run Application

Windows (PowerShell):

.\mvnw.cmd spring-boot:run


Mac/Linux:

./mvnw spring-boot:run

3️⃣ Open Browser
http://localhost:8080/login

🔑 Demo Login Credentials
Username: admin
Password: admin123


After login → redirected to secure dashboard.

🔒 Security Implementation

Spring Security filter chain configuration

Form-based authentication

Protected routes (all endpoints require login)

Custom post-login redirect

Logout support

CSRF protection enabled by default

🧪 What This Project Demonstrates

Secure web app configuration

Controller-based routing

Template rendering with Thymeleaf

Authentication flow handling

Maven-based build lifecycle

Git + GitHub project workflow

📌 Use Cases

Academic mini-project

Spring Boot learning project

Resume portfolio project

Spring Security demo app

MVC architecture reference

▶️ Future Enhancements

User registration module

Account management

Deposit / withdraw features

Database persistence (MySQL/PostgreSQL)

Role-based authorization (Admin/User)

Transaction history

REST API layer

Docker deployment

👨‍💻 Author

Gokul Reddy

GitHub: https://github.com/GokulReddy28

📄 License

This project is for educational and demonstration purposes.

⭐ If You Found This Useful

Give the repo a star ⭐ — it helps and motivates further improvements.
