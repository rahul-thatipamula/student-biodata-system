package com.student;

import com.student.model.Student;
import com.student.service.StudentService;
import com.student.util.ConsoleUtil;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import static com.student.util.ConsoleUtil.*;

public class App {

    private static final StudentService service = new StudentService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        service.initializeDatabase();
        printHeader();

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print(BOLD + "  Enter choice: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addStudent();
                case "2" -> viewAllStudents();
                case "3" -> searchStudent();
                case "4" -> updateStudent();
                case "5" -> deleteStudent();
                case "6" -> {
                    running = false;
                    printDivider();
                    printInfo("Thank you for using Student Bio Data System. Goodbye!");
                    printDivider();
                }
                default -> printError("Invalid choice. Please enter 1-6.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void addStudent() {
        printDivider();
        System.out.println(BOLD + CYAN + "  [ ADD NEW STUDENT ]" + RESET);
        printDivider();

        try {
            Student student = new Student();

            System.out.print("  Roll Number      : ");
            student.setRollNumber(scanner.nextLine().trim());

            System.out.print("  First Name       : ");
            student.setFirstName(scanner.nextLine().trim());

            System.out.print("  Last Name        : ");
            student.setLastName(scanner.nextLine().trim());

            System.out.print("  Father's Name    : ");
            student.setFatherName(scanner.nextLine().trim());

            System.out.print("  Mother's Name    : ");
            student.setMotherName(scanner.nextLine().trim());

            System.out.print("  Email            : ");
            student.setEmail(scanner.nextLine().trim());

            System.out.print("  Phone            : ");
            student.setPhone(scanner.nextLine().trim());

            System.out.print("  Date of Birth    (YYYY-MM-DD): ");
            String dobStr = scanner.nextLine().trim();
            if (!dobStr.isEmpty()) {
                student.setDateOfBirth(LocalDate.parse(dobStr));
            }

            System.out.print("  Gender (M/F/Other): ");
            student.setGender(scanner.nextLine().trim());

            System.out.print("  Blood Group      : ");
            student.setBloodGroup(scanner.nextLine().trim());

            System.out.print("  Address          : ");
            student.setAddress(scanner.nextLine().trim());

            System.out.print("  Department       : ");
            student.setDepartment(scanner.nextLine().trim());

            System.out.print("  Course           : ");
            student.setCourse(scanner.nextLine().trim());

            System.out.print("  Enrollment Year  : ");
            String yearStr = scanner.nextLine().trim();
            student.setEnrollmentYear(yearStr.isEmpty() ? 0 : Integer.parseInt(yearStr));

            int id = service.addStudent(student);
            printSuccess("Student added successfully with ID: " + id);

        } catch (DateTimeParseException e) {
            printError("Invalid date format. Please use YYYY-MM-DD.");
        } catch (NumberFormatException e) {
            printError("Invalid number entered.");
        } catch (IllegalArgumentException e) {
            printError(e.getMessage());
        } catch (SQLException e) {
            printError("Database error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        printDivider();
        System.out.println(BOLD + CYAN + "  [ ALL STUDENTS ]" + RESET);
        printDivider();

        try {
            List<Student> students = service.getAllStudents();
            if (students.isEmpty()) {
                printWarning("No students found in the database.");
                return;
            }

            ConsoleUtil.printTableHeader();
            for (Student s : students) {
                System.out.println(s);
            }
            ConsoleUtil.printTableFooter();
            printInfo("Total students: " + students.size());

        } catch (SQLException e) {
            printError("Database error: " + e.getMessage());
        }
    }

    private static void searchStudent() {
        printDivider();
        System.out.println(BOLD + CYAN + "  [ SEARCH STUDENT ]" + RESET);
        printDivider();

        System.out.print("  Enter keyword (name / email / roll no / dept / course): ");
        String keyword = scanner.nextLine().trim();

        try {
            List<Student> results = service.searchStudents(keyword);
            if (results.isEmpty()) {
                printWarning("No students matched \"" + keyword + "\".");
                return;
            }

            ConsoleUtil.printTableHeader();
            for (Student s : results) {
                System.out.println(s);
            }
            ConsoleUtil.printTableFooter();
            printInfo("Found " + results.size() + " result(s).");

        } catch (IllegalArgumentException e) {
            printError(e.getMessage());
        } catch (SQLException e) {
            printError("Database error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        printDivider();
        System.out.println(BOLD + CYAN + "  [ UPDATE STUDENT ]" + RESET);
        printDivider();

        try {
            System.out.print("  Enter Student ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            Student existing = service.getStudentById(id);
            if (existing == null) {
                printError("Student with ID " + id + " not found.");
                return;
            }

            System.out.println();
            System.out.println(existing.toDetailedString());
            System.out.println();
            printInfo("Press ENTER to keep current value.");
            System.out.println();

            String val;

            System.out.print("  Roll Number    [" + existing.getRollNumber() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setRollNumber(val);

            System.out.print("  First Name     [" + existing.getFirstName() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setFirstName(val);

            System.out.print("  Last Name      [" + existing.getLastName() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setLastName(val);

            System.out.print("  Father's Name  [" + existing.getFatherName() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setFatherName(val);

            System.out.print("  Mother's Name  [" + existing.getMotherName() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setMotherName(val);

            System.out.print("  Email          [" + existing.getEmail() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setEmail(val);

            System.out.print("  Phone          [" + existing.getPhone() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setPhone(val);

            System.out.print("  Date of Birth  [" + existing.getDateOfBirth() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setDateOfBirth(LocalDate.parse(val));

            System.out.print("  Gender         [" + existing.getGender() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setGender(val);

            System.out.print("  Blood Group    [" + existing.getBloodGroup() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setBloodGroup(val);

            System.out.print("  Address        [" + existing.getAddress() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setAddress(val);

            System.out.print("  Department     [" + existing.getDepartment() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setDepartment(val);

            System.out.print("  Course         [" + existing.getCourse() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setCourse(val);

            System.out.print("  Enrollment Year[" + existing.getEnrollmentYear() + "]: ");
            val = scanner.nextLine().trim();
            if (!val.isEmpty()) existing.setEnrollmentYear(Integer.parseInt(val));

            boolean updated = service.updateStudent(existing);
            if (updated) {
                printSuccess("Student updated successfully.");
            } else {
                printError("Failed to update student.");
            }

        } catch (NumberFormatException e) {
            printError("Invalid number entered.");
        } catch (DateTimeParseException e) {
            printError("Invalid date format. Please use YYYY-MM-DD.");
        } catch (IllegalArgumentException e) {
            printError(e.getMessage());
        } catch (SQLException e) {
            printError("Database error: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        printDivider();
        System.out.println(BOLD + CYAN + "  [ DELETE STUDENT ]" + RESET);
        printDivider();

        try {
            System.out.print("  Enter Student ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            Student existing = service.getStudentById(id);
            if (existing == null) {
                printError("Student with ID " + id + " not found.");
                return;
            }

            System.out.println();
            System.out.println(existing.toDetailedString());
            System.out.println();

            System.out.print(YELLOW + "  Are you sure? (y/n): " + RESET);
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("y") || confirm.equals("yes")) {
                boolean deleted = service.deleteStudent(id);
                if (deleted) {
                    printSuccess("Student deleted successfully.");
                } else {
                    printError("Failed to delete student.");
                }
            } else {
                printInfo("Delete cancelled.");
            }

        } catch (NumberFormatException e) {
            printError("Invalid ID entered.");
        } catch (IllegalArgumentException e) {
            printError(e.getMessage());
        } catch (SQLException e) {
            printError("Database error: " + e.getMessage());
        }
    }
}
