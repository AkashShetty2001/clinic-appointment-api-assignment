ALTER TABLE doctor
    ADD COLUMN department_id BIGINT,
    ADD CONSTRAINT fk_doctor_department FOREIGN KEY (department_id) REFERENCES department(id);