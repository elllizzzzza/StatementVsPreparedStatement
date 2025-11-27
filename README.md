# JDBC: Statement vs PreparedStatement

This project demonstrates the difference between Statement and PreparedStatement in JDBC, focusing on SQL Injection vulnerability, and shows how to use a PostgreSQL database running inside Docker.

## 🐳 1. Docker Setup

The project uses PostgreSQL 15 running inside Docker.

### 1.1 Start PostgreSQL
docker-compose up -d

### 1.2 Stop PostgreSQL
docker-compose down

### 1.3 Check running containers
docker ps

### 1.4 Connect to the DB inside container
docker exec -it pg-capstone psql -U postgres -d capstone


If your container name differs, adjust accordingly.

## 🛢 2. Database Setup

Run these commands inside PostgreSQL (psql):

### 2.1 Create table
CREATE TYPE user_role AS ENUM ('USER', 'ADMIN');

CREATE TABLE users (
id              SERIAL PRIMARY KEY,
name            VARCHAR(100) NOT NULL,
surname         VARCHAR(100) NOT NULL,
email           VARCHAR(150) UNIQUE NOT NULL,
username        VARCHAR(100) UNIQUE NOT NULL,
password        VARCHAR(255) NOT NULL,
role            user_role NOT NULL
);

### 2.2 Insert sample data
INSERT INTO users (name, surname, email, username, password, role)
VALUES
('John', 'Smith', 'john@example.com', 'johnny', '1234', 'USER'),
('Maria', 'Fox', 'maria@example.com', 'mariaf', '1234', 'ADMIN'),
('David', 'Brown', 'david@example.com', 'davidb', '1234', 'USER');

## 💣 3. SQL Injection Demonstration

This app tests two cases:

Vulnerable query using Statement

Safe query using PreparedStatement

Injection payload:

John' OR '1' = '1'

## 🧪 4. Java Code Overview
### 4.1 JDBC DriverManager Wrapper
public class DriverManager {

    private static final String URL = "jdbc:postgresql://localhost:5444/capstone";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

### 4.2 SQL Injection Using Statement (❌ Vulnerable)

❗ Behavior:

The payload:

John' OR '1' = '1'


turns the SQL into:

SELECT * FROM users WHERE name = 'John' OR '1' = '1'


Which means: return ALL rows.

### 4.3 Safe Query Using PreparedStatement (✅ Protected)

✔ Behavior:

Query remains safe:

WHERE name = 'John\' OR \'1\' = \'1'


This returns 0 results, preventing injection.

## 📓 5. Expected Output
Statement test: 

John Smith 

Maria Fox

David Brown


PrepStatement test:
(no output)
