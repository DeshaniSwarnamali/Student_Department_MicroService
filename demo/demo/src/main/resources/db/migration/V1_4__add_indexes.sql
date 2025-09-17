-- Add index on department name
CREATE INDEX idx_department_name ON department(name);

-- Add indexes on student table
CREATE INDEX idx_student_email ON student(email);
CREATE INDEX idx_student_grade ON student(grade);
