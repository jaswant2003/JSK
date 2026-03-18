# URL Shortener

## Features

* Shorten long URLs
* Redirect to original link
* Track click count
* View recent URLs
* Display click analytics chart

## Technologies Used

* Java (Spring Boot)
* MySQL
* Thymeleaf
* Bootstrap
* Chart.js

##  How to Run

1. Open project in VS Code / IntelliJ
2. Start MySQL
3. Create database: `urlshortener`
4. Update `application.properties`

spring.datasource.url=jdbc:mysql://localhost:3306/urlshortener
spring.datasource.username=your_username
spring.datasource.password=your_password

5. Run:

mvn spring-boot:run

6. Open:

http://localhost:8081


##  Screenshot

![Home Page](screenshots/Screenshot(99).png)

##  How It Works

* User enters a URL
* System generates short code
* Data stored in MySQL
* Short URL redirects to original
* Click count updates automatically

