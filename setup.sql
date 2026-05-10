-- ============================================
-- SQL Script: Employee Database Setup
-- Run this in MySQL before starting the app
-- ============================================

-- Step 1: Create Database
CREATE DATABASE IF NOT EXISTS emp_master;

-- Step 2: Use the database
USE emp_master;

-- Step 3: Create Table
CREATE TABLE IF NOT EXISTS emp (
    empno   INT          PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL
);

-- Step 4 (Optional): Verify table created
DESCRIBE emp;

-- Step 5 (Optional): Check records after running app
-- SELECT * FROM emp;
