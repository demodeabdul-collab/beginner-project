
package Gpacalculator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GpaComputer {
  
  //inner class to handle errors and corrections
  public static class ErrorHandler {

    //method to correct grade symbol based on score
    public static String correctGradeSymbol(double score) {
      if (score >= 70) {
        return "A";
      } else if (score >= 60) {
        return "B";
      } else if (score >= 50) {
        return "C";
      } else if (score >= 45) {
        return "D";
      } else {
        return "F";
      }
    }

    //method to convert grade symbol to grade point
    public static double gradePointFromSymbol(String gradeSymbol) {
      switch (gradeSymbol.toUpperCase()) {
        case "A":
          return 5.0;
        case "B":
          return 4.0;
        case "C":
          return 3.0;
        case "D":
          return 2.0;

        default:
          return 0.0;

      }

    }

    //method to validate a course record and set error flags if needed
    public static void validate(CourseRecord record) {

      if (record.getScore() < 0 || record.getScore() > 100) {
        record.setHasError(true);
        record.setErrorMessage("Score out of range");
      } else if (record.getCourseUnit() < 1 || record.getCourseUnit() > 6) {
        record.setHasError(true);
        record.setErrorMessage("Course unit is out of range");
      } else if (!correctGradeSymbol(record.getScore()).equals(record.getGradeSymbol())) {
        String corrected = correctGradeSymbol(record.getScore());
        record.setGradeSymbol(corrected);
        record.setErrorMessage("correted grade symbol");
      }

      if (!record.getHasError()) {

        double gp = gradePointFromSymbol(record.getGradeSymbol());
        record.setGradePoint(gp);
        record.setGradeCredit(gp * record.getCourseUnit());
      }
    }

  }

  //method to load semester data from csv file and return list of course records
  public List<CourseRecord> loadSemester(String filePath) throws IOException {
    List<CourseRecord> records = new ArrayList<>();
    BufferedReader br = new BufferedReader(new FileReader(filePath));
    String line;
    boolean firstLine = true;
    while ((line = br.readLine()) != null) {
      if (firstLine) {
        firstLine = false;
        continue;
      }
      String[] parts = line.split(",");
      try {
        String courseName = parts[0].trim();
        String courseCode = parts[1].trim();
        int courseUnit = Integer.parseInt(parts[2].trim());
        double score = Double.parseDouble(parts[3].trim());
        String gradeSymbol = parts[4].trim();
        CourseRecord record = new CourseRecord(courseCode, courseName, score, courseUnit, gradeSymbol);
        ErrorHandler.validate(record);
        records.add(record);
      } catch (NumberFormatException e) {
        System.out.println("Skipping bad row: " + line);
      }
    }
    br.close();
    return records;
  }

  //method to compute GPA from a list of course records
  public static double computeGpa(List<CourseRecord> records) {
    double totalCredit = 0.0;
    int totalUnits = 0;
    for (CourseRecord record : records) {
      if (record.getHasError())
        continue;
      totalCredit += record.getGradeCredit();
      totalUnits += record.getCourseUnit();
    }
    if (totalUnits == 0)
      return 0.0;
    return totalCredit / totalUnits;

  }

}
