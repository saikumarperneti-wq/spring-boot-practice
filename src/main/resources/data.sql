INSERT INTO patient
(name, birth_date, email, gender, blood_group, created_at, updated_at)
VALUES
    ('Rahul Sharma', '1992-05-15', 'rahul@gmail.com', 'MALE', 'A_POSITIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Priya Reddy', '1995-08-22', 'priya@gmail.com', 'FEMALE', 'O_POSITIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Arjun Kumar', '1988-11-10', 'arjun@gmail.com', 'MALE', 'B_POSITIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Sneha Patel', '1998-03-25', 'sneha@gmail.com', 'FEMALE', 'AB_POSITIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Karthik Rao', '1990-07-18', 'karthik@gmail.com', 'MALE', 'O_NEGATIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Karthik Sharma', '1995-07-18', 'karthik@gmail.com', 'MALE', 'O_NEGATIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Karthik Varma', '1980-07-18', 'karthik@gmail.com', 'MALE', 'O_NEGATIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Karthik Tyagi', '1985-07-18', 'karthik@gmail.com', 'MALE', 'A_NEGATIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO doctor
(name, specialization, email, created_at, updated_at)
VALUES
    ('Dr. Rajesh Kumar', 'Cardiology', 'rajesh.kumar@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Priya Sharma', 'Dermatology', 'priya.sharma@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Arjun Reddy', 'Orthopedics', 'arjun.reddy@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Sneha Patel', 'Neurology', 'sneha.patel@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Karthik Rao', 'Pediatrics', 'karthik.rao@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Ananya Mehta', 'Gynecology', 'ananya.mehta@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Vikram Singh', 'General Medicine', 'vikram.singh@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Neha Reddy', 'ENT', 'neha.reddy@hospital.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO professor (name, created_at, updated_at)
VALUES
    ('Dr. Rajesh Kumar', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Priya Sharma', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Arjun Reddy', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Sneha Patel', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Karthik Rao', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Ananya Mehta', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Vikram Singh', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Dr. Neha Agarwal', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO student (name, created_at, updated_at, admission_record_id)
VALUES
    ('Rahul Sharma', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Priya Reddy', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Arjun Kumar', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Sneha Patel', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Karthik Rao', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Ananya Mehta', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Vikram Singh', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Neha Agarwal', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Rohit Verma', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL),
    ('Divya Nair', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL);