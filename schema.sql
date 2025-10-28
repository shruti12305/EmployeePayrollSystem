CREATE DATABASE payroll_db;
USE payroll_db;

CREATE TABLE employee (
  emp_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  department VARCHAR(50),
  position VARCHAR(50),
  salary DOUBLE,
  date_of_joining DATE
);

CREATE TABLE payroll (
  payroll_id INT AUTO_INCREMENT PRIMARY KEY,
  emp_id INT,
  month VARCHAR(20),
  bonus DOUBLE,
  deductions DOUBLE,
  net_salary DOUBLE,
  FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
);