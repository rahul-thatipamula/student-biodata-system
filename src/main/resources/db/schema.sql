-- ============================================
-- Student Bio Data System - Database Schema
-- ============================================

CREATE TABLE IF NOT EXISTS students (
    id              SERIAL PRIMARY KEY,
    roll_number     VARCHAR(20)  NOT NULL UNIQUE,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50)  NOT NULL,
    father_name     VARCHAR(100),
    mother_name     VARCHAR(100),
    email           VARCHAR(100) NOT NULL UNIQUE,
    phone           VARCHAR(15),
    date_of_birth   DATE,
    gender          VARCHAR(10),
    blood_group     VARCHAR(5),
    address         TEXT,
    department      VARCHAR(100),
    course          VARCHAR(100),
    enrollment_year INT,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Index for faster searches
CREATE INDEX IF NOT EXISTS idx_students_email ON students(email);
CREATE INDEX IF NOT EXISTS idx_students_name  ON students(first_name, last_name);
CREATE INDEX IF NOT EXISTS idx_students_roll  ON students(roll_number);
