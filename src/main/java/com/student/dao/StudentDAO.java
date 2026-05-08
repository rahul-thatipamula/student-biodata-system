package com.student.dao;

import com.student.config.DatabaseConfig;
import com.student.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public int addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (roll_number, first_name, last_name, father_name, mother_name, email, phone, date_of_birth, gender, blood_group, address, department, course, enrollment_year) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setStudentParameters(ps, student);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }

    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";
        List<Student> students = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) students.add(mapResultSetToStudent(rs));
        }
        return students;
    }

    public Student getStudentById(int id) throws SQLException {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSetToStudent(rs);
            }
        }
        return null;
    }

    public List<Student> searchStudents(String keyword) throws SQLException {
        String sql = "SELECT * FROM students WHERE LOWER(first_name) LIKE ? OR LOWER(last_name) LIKE ? OR LOWER(email) LIKE ? OR LOWER(roll_number) LIKE ? OR LOWER(department) LIKE ? OR LOWER(course) LIKE ? ORDER BY id";
        List<Student> students = new ArrayList<>();
        String pattern = "%" + keyword.toLowerCase() + "%";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 6; i++) ps.setString(i, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) students.add(mapResultSetToStudent(rs));
            }
        }
        return students;
    }

    public boolean updateStudent(Student student) throws SQLException {
        String sql = "UPDATE students SET roll_number = ?, first_name = ?, last_name = ?, father_name = ?, mother_name = ?, email = ?, phone = ?, date_of_birth = ?, gender = ?, blood_group = ?, address = ?, department = ?, course = ?, enrollment_year = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            setStudentParameters(ps, student);
            ps.setInt(15, student.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students (id SERIAL PRIMARY KEY, roll_number VARCHAR(20) NOT NULL UNIQUE, first_name VARCHAR(50) NOT NULL, last_name VARCHAR(50) NOT NULL, father_name VARCHAR(100), mother_name VARCHAR(100), email VARCHAR(100) NOT NULL UNIQUE, phone VARCHAR(15), date_of_birth DATE, gender VARCHAR(10), blood_group VARCHAR(5), address TEXT, department VARCHAR(100), course VARCHAR(100), enrollment_year INT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    private void setStudentParameters(PreparedStatement ps, Student s) throws SQLException {
        ps.setString(1, s.getRollNumber());
        ps.setString(2, s.getFirstName());
        ps.setString(3, s.getLastName());
        ps.setString(4, s.getFatherName());
        ps.setString(5, s.getMotherName());
        ps.setString(6, s.getEmail());
        ps.setString(7, s.getPhone());
        ps.setDate(8, s.getDateOfBirth() != null ? Date.valueOf(s.getDateOfBirth()) : null);
        ps.setString(9, s.getGender());
        ps.setString(10, s.getBloodGroup());
        ps.setString(11, s.getAddress());
        ps.setString(12, s.getDepartment());
        ps.setString(13, s.getCourse());
        ps.setInt(14, s.getEnrollmentYear());
    }

    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setRollNumber(rs.getString("roll_number"));
        student.setFirstName(rs.getString("first_name"));
        student.setLastName(rs.getString("last_name"));
        student.setFatherName(rs.getString("father_name"));
        student.setMotherName(rs.getString("mother_name"));
        student.setEmail(rs.getString("email"));
        student.setPhone(rs.getString("phone"));
        Date dob = rs.getDate("date_of_birth");
        student.setDateOfBirth(dob != null ? dob.toLocalDate() : null);
        student.setGender(rs.getString("gender"));
        student.setBloodGroup(rs.getString("blood_group"));
        student.setAddress(rs.getString("address"));
        student.setDepartment(rs.getString("department"));
        student.setCourse(rs.getString("course"));
        student.setEnrollmentYear(rs.getInt("enrollment_year"));
        student.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        Timestamp updatedTs = rs.getTimestamp("updated_at");
        student.setUpdatedAt(updatedTs != null ? updatedTs.toLocalDateTime() : null);
        return student;
    }
}
