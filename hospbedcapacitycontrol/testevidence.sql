
USE hospital_bed_capacity_control;

-- Test 1: Successful admission

INSERT INTO admissions
(patient_name, ward_id, admission_date, status)
VALUES
('Rahul', 1, '2026-11-27', 'Admitted');

SELECT * FROM admissions;

-- Test 2: Update admission

UPDATE admissions
SET patient_name = 'Rahul Kumar'
WHERE admission_id = 3;

SELECT * FROM admission_audit;

-- Test 3: Delete admission

DELETE FROM admissions
WHERE admission_id = 3;

SELECT * FROM admission_audit;

-- Test 4: Attempt to exceed ward capacity
-- General Ward has capacity 2 and currently has 1 occupied bed.
-- First row would fill it; second row should be rejected.

INSERT INTO admissions
(patient_name, ward_id, admission_date, status)
VALUES
('Karthik', 1, '2026-11-28', 'Admitted'),
('Divya', 1, '2026-11-28', 'Admitted');

-- The multi-row INSERT above is expected to fail.
-- Run the following verification queries separately afterward.

SELECT * FROM admissions;

SELECT * FROM admission_audit;

SELECT
    w.ward_name,
    w.bed_capacity,
    COUNT(a.admission_id) AS occupied_beds
FROM wards w
LEFT JOIN admissions a
    ON w.ward_id = a.ward_id
    AND a.status = 'Admitted'
GROUP BY w.ward_id, w.ward_name, w.bed_capacity;
