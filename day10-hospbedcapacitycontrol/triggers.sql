
USE hospital_bed_capacity_control;

DROP TRIGGER IF EXISTS trg_check_bed_capacity;
DROP TRIGGER IF EXISTS trg_admission_insert;
DROP TRIGGER IF EXISTS trg_admission_update;
DROP TRIGGER IF EXISTS trg_admission_delete;

DELIMITER $$

-- Task 1: Check ward capacity before admission

CREATE TRIGGER trg_check_bed_capacity
BEFORE INSERT ON admissions
FOR EACH ROW
BEGIN
    DECLARE v_capacity INT;
    DECLARE v_occupied INT;

    SELECT bed_capacity
    INTO v_capacity
    FROM wards
    WHERE ward_id = NEW.ward_id;

    SELECT COUNT(*)
    INTO v_occupied
    FROM admissions
    WHERE ward_id = NEW.ward_id
    AND status = 'Admitted';

    IF NEW.status = 'Admitted'
       AND v_occupied >= v_capacity THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Ward is full. Admission rejected';

    END IF;
END$$

-- Task 2: Audit after insertion

CREATE TRIGGER trg_admission_insert
AFTER INSERT ON admissions
FOR EACH ROW
BEGIN
    INSERT INTO admission_audit (
        admission_id,
        action_type,
        new_patient_name,
        new_ward_id,
        action_by,
        action_time
    )
    VALUES (
        NEW.admission_id,
        'INSERT',
        NEW.patient_name,
        NEW.ward_id,
        USER(),
        NOW()
    );
END$$

-- Audit after update

CREATE TRIGGER trg_admission_update
AFTER UPDATE ON admissions
FOR EACH ROW
BEGIN
    INSERT INTO admission_audit (
        admission_id,
        action_type,
        old_patient_name,
        new_patient_name,
        old_ward_id,
        new_ward_id,
        action_by,
        action_time
    )
    VALUES (
        OLD.admission_id,
        'UPDATE',
        OLD.patient_name,
        NEW.patient_name,
        OLD.ward_id,
        NEW.ward_id,
        USER(),
        NOW()
    );
END$$

-- Audit after deletion

CREATE TRIGGER trg_admission_delete
AFTER DELETE ON admissions
FOR EACH ROW
BEGIN
    INSERT INTO admission_audit (
        admission_id,
        action_type,
        old_patient_name,
        old_ward_id,
        action_by,
        action_time
    )
    VALUES (
        OLD.admission_id,
        'DELETE',
        OLD.patient_name,
        OLD.ward_id,
        USER(),
        NOW()
    );
END$$

DELIMITER ;

SHOW TRIGGERS;
