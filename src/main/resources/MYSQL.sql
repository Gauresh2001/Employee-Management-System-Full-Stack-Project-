CREATE DATABASE employee_db;

USE employee_db;


CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50)
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100),
    password VARCHAR(255),
    role_id BIGINT,
    FOREIGN KEY (role_id)
        REFERENCES roles(id)
);

CREATE TABLE employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email VARCHAR(150),
    department VARCHAR(100),
    salary DOUBLE
);

DROP DATABASE employee_db;

CREATE DATABASE employee_db;

USE employee_db;

SHOW TABLES;
SELECT * FROM users;

SELECT * FROM employees;
