
CREATE DATABASE IF NOT EXISTS hospital_bed_capacity_control;

USE hospital_bed_capacity_control;

CREATE TABLE wards (
    ward_id INT PRIMARY KEY,
    ward_name VARCHAR(100),
    bed_capacity INT NOT NULL,
    CHECK (bed_capacity > 0)
);

CREATE TABLE admissions (
    admission_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100) NOT NULL,
    ward_id INT NOT NULL,
    admission_date DATE NOT NULL,
    status VARCHAR(30) DEFAULT 'Admitted',
    FOREIGN KEY (ward_id) REFERENCES wards(ward_id)
);

CREATE TABLE admission_audit (
    audit_id INT PRIMARY KEY AUTO_INCREMENT,
    admission_id INT,
    action_type VARCHAR(20),
    old_patient_name VARCHAR(100),
    new_patient_name VARCHAR(100),
    old_ward_id INT,
    new_ward_id INT,
    action_by VARCHAR(100),
    action_time DATETIME
);

SHOW TABLES;


USE hospital_bed_capacity_control;

INSERT INTO wards VALUES
(1, 'General Ward', 2),
(2, 'ICU', 1),
(3, 'Pediatric Ward', 3);

INSERT INTO admissions
(patient_name, ward_id, admission_date, status)
VALUES
('Arun', 1, '2026-11-25', 'Admitted'),
('Priya', 2, '2026-11-26', 'Admitted');

SELECT * FROM wards;
SELECT * FROM admissions;
