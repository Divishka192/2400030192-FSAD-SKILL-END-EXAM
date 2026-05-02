-- ========================================
-- FSAD End Exam - MySQL Setup Script
-- ========================================
-- 
-- This script creates the MySQL database for the Hibernate ORM project.
-- 
-- Usage:
-- Option 1: mysql -u root -p < setup.sql
-- Option 2: In MySQL shell: source setup.sql;
-- 
-- Prerequisites:
-- - MySQL Server must be running
-- - Root user access required
--
-- ========================================

-- Drop existing database if it exists (optional)
-- Uncomment the next line to drop and recreate
-- DROP DATABASE IF EXISTS fsad_end_exam;

-- Create the database with UTF-8 character set
CREATE DATABASE IF NOT EXISTS fsad_end_exam 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Select the database
USE fsad_end_exam;

-- Display confirmation
SELECT CONCAT('Database created successfully at ', NOW()) AS Status;

-- Show current database
SELECT DATABASE() AS 'Current Database';

-- Note: Hibernate will auto-create the 'restaurant' table based on the @Entity class
-- So we don't need to create it manually. The table will be created when the application runs
-- with hbm2ddl.auto=update in hibernate.cfg.xml

-- If you want to manually create the table for reference, uncomment below:
/*
CREATE TABLE IF NOT EXISTS restaurant (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    date DATE,
    status VARCHAR(100),
    rating DOUBLE,
    location VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
*/

-- Create a non-root user for the application (optional, for security)
-- Uncomment below to create an application user:
/*
-- Create user (if it doesn't exist)
CREATE USER IF NOT EXISTS 'fsad_user'@'localhost' IDENTIFIED BY 'fsad_password';

-- Grant privileges
GRANT ALL PRIVILEGES ON fsad_end_exam.* TO 'fsad_user'@'localhost';

-- Apply privileges
FLUSH PRIVILEGES;

-- Verify user creation
SELECT User, Host FROM mysql.user WHERE User='fsad_user';
*/

-- Display final status
SHOW DATABASES LIKE 'fsad_end_exam';
SHOW TABLES FROM fsad_end_exam;
