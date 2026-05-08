package com.student.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Student entity — maps to the 'students' table.
 */
public class Student {

    private int id;
    private String rollNumber;
    private String firstName;
    private String lastName;
    private String fatherName;
    private String motherName;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String gender;
    private String bloodGroup;
    private String address;
    private String department;
    private String course;
    private int enrollmentYear;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ── Constructors ────────────────────────────────────────────

    public Student() {}

    public Student(String rollNumber, String firstName, String lastName,
                   String fatherName, String motherName, String email, String phone,
                   LocalDate dateOfBirth, String gender, String bloodGroup,
                   String address, String department, String course, int enrollmentYear) {
        this.rollNumber      = rollNumber;
        this.firstName       = firstName;
        this.lastName        = lastName;
        this.fatherName      = fatherName;
        this.motherName      = motherName;
        this.email           = email;
        this.phone           = phone;
        this.dateOfBirth     = dateOfBirth;
        this.gender          = gender;
        this.bloodGroup      = bloodGroup;
        this.address         = address;
        this.department      = department;
        this.course          = course;
        this.enrollmentYear  = enrollmentYear;
    }

    // ── Getters & Setters ───────────────────────────────────────

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }
    public void setMotherName(String motherName) { this.motherName = motherName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) { this.enrollmentYear = enrollmentYear; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // ── Display ─────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format(
            "| %-4d | %-12s | %-12s | %-12s | %-22s | %-12s | %-10s | %-6s | %-5s | %-12s | %-15s | %-5d |",
            id,
            rollNumber != null ? rollNumber : "N/A",
            firstName, lastName, email,
            phone != null ? phone : "N/A",
            dateOfBirth != null ? dateOfBirth.toString() : "N/A",
            gender != null ? gender : "N/A",
            bloodGroup != null ? bloodGroup : "N/A",
            department != null ? department : "N/A",
            course != null ? course : "N/A",
            enrollmentYear
        );
    }

    /**
     * Returns a detailed, card-style view of this student.
     */
    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("+------------------------------------------------+\n");
        sb.append("|              STUDENT DETAILS                   |\n");
        sb.append("+------------------------------------------------+\n");
        sb.append(String.format("|  ID             : %-28d |\n", id));
        sb.append(String.format("|  Roll Number    : %-28s |\n", rollNumber != null ? rollNumber : "N/A"));
        sb.append(String.format("|  Name           : %-28s |\n", firstName + " " + lastName));
        sb.append(String.format("|  Father's Name  : %-28s |\n", fatherName != null ? fatherName : "N/A"));
        sb.append(String.format("|  Mother's Name  : %-28s |\n", motherName != null ? motherName : "N/A"));
        sb.append(String.format("|  Email          : %-28s |\n", email));
        sb.append(String.format("|  Phone          : %-28s |\n", phone != null ? phone : "N/A"));
        sb.append(String.format("|  Date of Birth  : %-28s |\n", dateOfBirth != null ? dateOfBirth : "N/A"));
        sb.append(String.format("|  Gender         : %-28s |\n", gender != null ? gender : "N/A"));
        sb.append(String.format("|  Blood Group    : %-28s |\n", bloodGroup != null ? bloodGroup : "N/A"));
        sb.append(String.format("|  Address        : %-28s |\n", address != null ? address : "N/A"));
        sb.append(String.format("|  Department     : %-28s |\n", department != null ? department : "N/A"));
        sb.append(String.format("|  Course         : %-28s |\n", course != null ? course : "N/A"));
        sb.append(String.format("|  Enrollment Year: %-28d |\n", enrollmentYear));
        sb.append("+------------------------------------------------+");
        return sb.toString();
    }
}
