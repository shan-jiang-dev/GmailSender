# 🐌 SnailMail Sender

A lightweight email-sending application built with **Java and Spring Boot**. SnailMail Sender provides a simple interface for composing and sending emails through Gmail SMTP.

## ✨ Features

- **Send Emails** – Send emails to recipients using Gmail SMTP.
- **Simple Email Composition** – Enter the recipient, subject, and message content.
- **Thymeleaf Integration** – Use a server-rendered interface for email composition.
- **SMTP Integration** – Send emails using Spring Boot's JavaMailSender.
- **Form Handling** – Process email requests using Spring MVC.

## 🔗 Related Project

This project is part of the SnailMail email management system and works alongside [SnailMailReceiver](https://github.com/shan-jiang-dev/SnailMailReceiver), which handles email retrieval and inbox management.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 4.2.0 | Backend Framework |
| Spring MVC | Web Layer |
| Spring Mail | Email Sending |
| Thymeleaf | Frontend Template Engine |
| Maven | Dependency Management |
| Lombok | Reduce Boilerplate Code |

## 📂 Project Structure

```text
SnailMailSender/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/GEmailSender/
│       │       ├── Controller/
│       │       ├── Service/
│       │       └── Model/
│       │
│       └── resources/
│           ├── templates/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## ⚙️ Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/shan-jiang-dev/SnailMailSender.git
```

### 2. Configure Gmail SMTP

Add the following configuration to `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=${GMAIL_USERNAME}
spring.mail.password=${GMAIL_APP_PASSWORD}

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

Use a Gmail App Password instead of your regular Gmail password.

Set your Gmail credentials as environment variables before running the application. Never commit passwords or sensitive credentials to GitHub.

### 3. Run the Application

Run the Spring Boot application from Eclipse or use Maven:

```bash
./mvnw spring-boot:run
```

### 4. Open the Application

Open your browser and navigate to:

```text
http://localhost:8080
```

## 📧 How It Works

1. The user enters the recipient's email address, subject, and message.
2. Spring MVC handles the submitted email form.
3. The controller passes the email request to the service layer.
4. `JavaMailSender` and `SimpleMailMessage` prepare and send the email through Gmail SMTP.
5. The application returns feedback based on the sending result.

## 📄 License

This project is licensed under the MIT License.
