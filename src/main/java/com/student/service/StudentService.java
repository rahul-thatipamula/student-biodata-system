package com.student.service;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import java.sql.SQLException;
import java.util.List;

/**
 * Service layer — adds validation and business logic on top of the DAO.
 */
public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    /**
     * Initialise the database table on startup.
     */
    public void initializeDatabase() {
        try {
            studentDAO.createTableIfNotExists();
            System.out.println("[OK] Database initialised successfully.");
        } catch (SQLException e) {
            System.err.println("[ERROR] Failed to initialise database: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Validates and adds a student.
     */
    public int addStudent(Student student) throws SQLException {
        // Basic validation
        if (student.getRollNumber() == null || student.getRollNumber().isBlank()) {
            throw new IllegalArgumentException("Roll number is required.");
        }
        if (student.getFirstName() == null || student.getFirstName().isBlank()) {
            throw new IllegalArgumentException("First name is required.");
        }
        if (student.getLastName() == null || student.getLastName().isBlank()) {
            throw new IllegalArgumentException("Last name is required.");
        }
        if (student.getEmail() == null || student.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }
        if (!student.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        return studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public Student getStudentById(int id) throws SQLException {
        return studentDAO.getStudentById(id);
    }

    public List<Student> searchStudents(String keyword) throws SQLException {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Search keyword cannot be empty.");
        }
        return studentDAO.searchStudents(keyword);
    }

    public boolean updateStudent(Student student) throws SQLException {
        if (studentDAO.getStudentById(student.getId()) == null) {
            throw new IllegalArgumentException("Student with ID " + student.getId() + " not found.");
        }
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int id) throws SQLException {
        if (studentDAO.getStudentById(id) == null) {
            throw new IllegalArgumentException("Student with ID " + id + " not found.");
        }
        return studentDAO.deleteStudent(id);
    }
}
