package Gpacalculator;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;

public class TranscriptGenerator {
    public void generateTranscript(
            String studentName,
            String studentId,
            String department,
            LinkedHashMap<String, List<CourseRecord>> semesterData,
            List<Double> semesterGPAs,
            double cgpa,
            String outputPath) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(outputPath));
        pw.println("=".repeat(60));
        pw.println("         OFFICIAL ACADEMIC TRANSCRIPT");
        pw.println("=".repeat(60));
        pw.println("Student Name : " + studentName);
        pw.println("Student ID   : " + studentId);
        pw.println("Department   : " + department);
        pw.println("Date Issued  : " + LocalDate.now());
        pw.println("=".repeat(60));
        int idx = 0;
        for (String label : semesterData.keySet()) {
            List<CourseRecord> records = semesterData.get(label);
            double gpa = semesterGPAs.get(idx++);

            pw.println("\n" + label.toUpperCase());
            pw.println("-".repeat(60));

            for (CourseRecord r : records) {
                if (r.getHasError()) {
                    pw.println(r.getCourseCode() + " - EXCLUDED: " + r.getErrorMessage());
                } else {
                    pw.printf("%-10s %-30s Unit:%-2d Grade:%-2s Credit:%.1f%n",
                            r.getCourseCode(), r.getCourseName(),
                            r.getCourseUnit(), r.getGradeSymbol(), r.getGradeCredit());
                }
            }

            pw.println("-".repeat(60));
            pw.printf("Semester GPA: %.2f%n", gpa);
        }
        pw.println("\n" + "=".repeat(60));
        pw.println("CUMULATIVE SUMMARY");
        pw.println("=".repeat(60));
        pw.printf("CGPA : %.2f / 5.00%n", cgpa);
        pw.println("=".repeat(60));

        pw.close();
        System.out.println("Transcript saved to: " + outputPath);
    }
}
