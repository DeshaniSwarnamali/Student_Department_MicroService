ALTER TABLE student
ADD CONSTRAINT fk_student_department
FOREIGN KEY (dep_id)
REFERENCES department(dep_id);
