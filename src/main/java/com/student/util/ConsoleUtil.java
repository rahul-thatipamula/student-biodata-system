package com.student.util;

/**
 * Utility helpers for pretty console output.
 */
public class ConsoleUtil {

    // ANSI colour codes
    public static final String RESET   = "\u001B[0m";
    public static final String RED     = "\u001B[31m";
    public static final String GREEN   = "\u001B[32m";
    public static final String YELLOW  = "\u001B[33m";
    public static final String CYAN    = "\u001B[36m";
    public static final String BOLD    = "\u001B[1m";
    public static final String BLUE    = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";

    private ConsoleUtil() {}  // utility class

    public static void printHeader() {
        System.out.println();
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "║       Student Bio Data System  v1.0          ║" + RESET);
        System.out.println(CYAN + BOLD + "║       ─────────────────────────              ║" + RESET);
        System.out.println(CYAN + BOLD + "║       Powered by Java + PostgreSQL           ║" + RESET);
        System.out.println(CYAN + BOLD + "╚══════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    public static void printMenu() {
        System.out.println(YELLOW + "═══════ Student Bio Data System ═══════" + RESET);
        System.out.println();
        System.out.println(BOLD + "  1." + RESET + "  Add Student");
        System.out.println(BOLD + "  2." + RESET + "  View All Students");
        System.out.println(BOLD + "  3." + RESET + "  Search Student");
        System.out.println(BOLD + "  4." + RESET + "  Update Student");
        System.out.println(BOLD + "  5." + RESET + "  Delete Student");
        System.out.println(BOLD + "  6." + RESET + RED + "  Exit" + RESET);
        System.out.println();
    }

    public static void printTableHeader() {
        String divider = "+------+--------------+--------------+--------------+------------------------+--------------+------------+--------+-------+--------------+-----------------+-------+";
        String header  = String.format("| %-4s | %-12s | %-12s | %-12s | %-22s | %-12s | %-10s | %-6s | %-5s | %-12s | %-15s | %-5s |",
                "ID", "Roll No", "First Name", "Last Name", "Email", "Phone", "DOB", "Gender", "Blood", "Department", "Course", "Year");

        System.out.println(CYAN + divider + RESET);
        System.out.println(CYAN + BOLD + header + RESET);
        System.out.println(CYAN + divider + RESET);
    }

    public static void printTableFooter() {
        String divider = "+------+--------------+--------------+--------------+------------------------+--------------+------------+--------+-------+--------------+-----------------+-------+";
        System.out.println(CYAN + divider + RESET);
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + "[OK] " + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + "[ERROR] " + message + RESET);
    }

    public static void printInfo(String message) {
        System.out.println(BLUE + "[INFO] " + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(YELLOW + "[WARN] " + message + RESET);
    }

    public static void printDivider() {
        System.out.println(CYAN + "──────────────────────────────────────────" + RESET);
    }
}
