package Gpacalculator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Scanner;

public class Main {

    static LinkedHashMap<String, List<CourseRecord>> semesterData = new LinkedHashMap<>();
    static List<Double> semesterGPAs = new ArrayList<>();
    static GpaComputer computer = new GpaComputer();
    static Scanner scanner = new Scanner(System.in);
     
    //print menu to console
    public static void printMenu() {
        System.out.println("────────── Main Menu ──────────────────────");
        System.out.println("[1] View semester result");
        System.out.println("[2] View cumulative result (CGPA)");
        System.out.println("[3] Generate transcript");
        System.out.println("[4] Load another semester");
        System.out.println("[0] Exit");
    }
     
    //main method
    public static void main(String[] args) {

        int option;
        loadSemesterFile(); // Load initial semester data
        do {
            printMenu();
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                option = -1; // triggers the default case in your switch
            }
            switch (option) {
                case 1 -> viewSemesterResult();
                case 2 -> viewCumulativeResult();
                case 3 -> generateTranscript();
                case 4 -> loadSemesterFile();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option, try again.");
            }
        } while (option != 0);
    }
     
    //method to load semester data from csv file
    static void loadSemesterFile() {
        System.out.print("Enter path to CSV file: ");
        String path = scanner.nextLine().trim();
        System.out.print("Enter a label (e.g. Semester 1): ");
        String label = scanner.nextLine().trim();

        try {
            List<CourseRecord> records = computer.loadSemester(path);
            double gpa = GpaComputer.computeGpa(records);
            semesterData.put(label, records);
            semesterGPAs.add(gpa);
            System.out.println(label + " loaded! GPA: " + gpa);
        } catch (Exception e) {
            System.out.println("Could not load file: " + e.getMessage());
        }
    }

    //method to view semester result
    static void viewSemesterResult() {
        if (semesterData.isEmpty()) {
            System.out.println("No data loaded");
            return;
        }
        List<String> keys = new ArrayList<>(semesterData.keySet());
        for (int i = 0; i < keys.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + keys.get(i));
        }
        System.out.print("Select semester: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            choice = -1; // triggers the default case in your switch
        }
        if (choice < 0 || choice >= keys.size()) {
            System.out.println("Invalid selection.");
            return;
        }
        String selectedLabel = keys.get(choice);
        List<CourseRecord> records = semesterData.get(selectedLabel);
        double gpa = semesterGPAs.get(choice);
        System.out.println("\n── " + selectedLabel + " ──────────────────────");
        for (CourseRecord record : records) {
            System.out.println(record);
        }
        System.out.printf("Semester GPA: %.2f%n", gpa);
    }

    //method to view cumulative result
    static void viewCumulativeResult() {
        if (semesterData.isEmpty()) {
            System.out.println("No data loaded");
            return;
        }
        List<String> keys = new ArrayList<>(semesterData.keySet());
        for (int i = 0; i < keys.size(); i++) {
            System.out.printf("%-20s GPA: %.2f%n", keys.get(i), semesterGPAs.get(i));
        }
        List<CourseRecord> allRecords = new ArrayList<>();
        for (List<CourseRecord> sem : semesterData.values()) {
            allRecords.addAll(sem);
        }
        double cgpa = GpaComputer.computeGpa(allRecords);
        System.out.printf("CGPA: %.2f / 5.00%n", cgpa);
    }

    //method to generate transcript
    static void generateTranscript() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter department: ");
        String dept = scanner.nextLine().trim();

        double cgpa = GpaComputer.computeGpa(allRecords());
        TranscriptGenerator gen = new TranscriptGenerator();
        try {
            gen.generateTranscript(name, id, dept, semesterData, semesterGPAs, cgpa, id + "_transcript.txt");
        } catch (IOException e) {
            System.out.println("Could not write transcript: " + e.getMessage());
        }
    }

    //helper method to get all course records across semesters
    static List<CourseRecord> allRecords() {
        List<CourseRecord> all = new ArrayList<>();
        for (List<CourseRecord> sem : semesterData.values()) {
            all.addAll(sem);
        }
        return all;
    }

}
