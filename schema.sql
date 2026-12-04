-- Relational Database Schema Reference for School Transport Route and Fee Management System
CREATE DATABASE IF NOT EXISTS school_transport_db;
USE school_transport_db;

CREATE TABLE bus_routes (
    route_id VARCHAR(10) PRIMARY KEY,
    route_name VARCHAR(100) NOT NULL,
    bus_number VARCHAR(20) UNIQUE NOT NULL,
    driver_name VARCHAR(80) NOT NULL,
    capacity INT NOT NULL CHECK (capacity > 0),
    occupied_seats INT DEFAULT 0,
    base_monthly_fee DECIMAL(10,2) NOT NULL
);

CREATE TABLE route_stops (
    stop_id INT AUTO_INCREMENT PRIMARY KEY,
    route_id VARCHAR(10) NOT NULL,
    stop_name VARCHAR(100) NOT NULL,
    FOREIGN KEY (route_id) REFERENCES bus_routes(route_id) ON DELETE CASCADE
);

CREATE TABLE students (
    student_id VARCHAR(15) PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    contact_no VARCHAR(10) NOT NULL,
    grade VARCHAR(20) NOT NULL,
    route_id VARCHAR(10),
    stop_name VARCHAR(100),
    total_fee DECIMAL(10,2) NOT NULL,
    paid_fee DECIMAL(10,2) DEFAULT 0.00,
    FOREIGN KEY (route_id) REFERENCES bus_routes(route_id)
);

CREATE TABLE fee_transactions (
    receipt_id VARCHAR(20) PRIMARY KEY,
    student_id VARCHAR(15) NOT NULL,
    amount_paid DECIMAL(10,2) NOT NULL,
    payment_mode VARCHAR(30) NOT NULL,
    payment_date DATE NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);
