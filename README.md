# Kimwanyi SACCO Management System

Kimwanyi SACCO Management System is a Jakarta EE web application for managing SACCO member registration, member authentication, savings transactions, internal transfers, loan applications, loan approvals, loan repayments, and member account statements.

## Technology Stack

- Java 15+
- Jakarta Faces 4
- CDI / Weld
- PrimeFaces 15
- Hibernate ORM
- MySQL
- JasperReports
- Apache Commons Email
- Maven
- Apache Tomcat 11

## Prerequisites

Install the following before running the system:

- JDK 15 or newer
- Maven
- MySQL Server
- Apache Tomcat 11

Confirm Java and Maven are available:

```bash
java -version
mvn -version
```

## Database Setup

Create a MySQL database named `Sacco`:

```sql
CREATE DATABASE Sacco;
```

The current database connection is configured in:

```text
src/main/java/com/kimwanyi/sacco/common/util/HibernateUtil.java
```

Default configuration:

```java
.jdbcUrl("jdbc:mysql://localhost:3306/Sacco")
.jdbcCredentials("user", "password")
```

Update the username or password in `HibernateUtil.java` if your MySQL setup is different.

Hibernate is configured with:

```java
.schemaToolingAction(Action.UPDATE)
```

This means Hibernate will create or update mapped tables when the application starts. For existing databases, verify enum/string columns are large enough for newer values such as transaction types.

## Build the Project

From the project root, run:

```bash
mvn clean package
```

The WAR file will be created at:

```text
target/Kimwayi-Sacco-Management-System.war
```

## Deploy on Tomcat 11

Copy the generated WAR file into Tomcat's `webapps` directory:

```text
apache-tomcat-11/webapps/
```

Then start Tomcat:

```bash
catalina run
```

On Windows, you can also run:

```bash
startup.bat
```

After deployment, open:

```text
http://localhost:8080/Kimwayi-Sacco-Management-System/
```

## Main Pages

Member login:

```text
http://localhost:8080/Kimwayi-Sacco-Management-System/login.xhtml
```

Member signup:

```text
http://localhost:8080/Kimwayi-Sacco-Management-System/pages/member/signup.xhtml
```

Admin login:

```text
http://localhost:8080/Kimwayi-Sacco-Management-System/pages/admin/login.xhtml
```

Member dashboard:

```text
http://localhost:8080/Kimwayi-Sacco-Management-System/pages/member/dashboard.xhtml
```

Admin dashboard:

```text
http://localhost:8080/Kimwayi-Sacco-Management-System/pages/admin/dashboard.xhtml
```

## Basic Run Flow

1. Start MySQL.
2. Create the `Sacco` database.
3. Build the project with `mvn clean package`.
4. Deploy the WAR to Tomcat 11.
5. Start Tomcat.
6. Open the application in the browser.
7. Register a member from the member signup page.
8. Approve the member application from the admin portal.
9. Log in as the approved member and use member features.

## Notes

- Password hashing is not implemented yet.
- Email sending uses the existing `EmailService` SMTP configuration.
- Generated statement PDFs are streamed to the browser and are not stored permanently.
- Member pages use the logged-in member from the session; member-specific database queries should not accept member IDs from the UI.
- Admin features require an admin record to exist in the database.

## Troubleshooting

If the application cannot connect to MySQL, check:

- MySQL server is running.
- The `Sacco` database exists.
- The username/password in `HibernateUtil.java` match your local MySQL credentials.
- Port `3306` is available.

If Tomcat shows deployment errors, check:

- You are using Tomcat 11.
- The built WAR exists in `target/`.
- Maven finished with `BUILD SUCCESS`.
- The server logs in `tomcat/logs/catalina.out` or the console output.
