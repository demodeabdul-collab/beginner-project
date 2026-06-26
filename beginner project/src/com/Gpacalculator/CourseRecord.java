package Gpacalculator;

public class CourseRecord {
    private String courseName;
    private String courseCode;
    private double score;
    private int courseUnit;
    private String gradeSymbol;
    private boolean hasError;
    private String errorMessage;
    private double gradePoint;
    private double gradeCredit;

    public CourseRecord(String courseCode, String courseName, double score, int courseUnit, 
     String gradeSymbol){
     this.courseName = courseName;
     this.courseCode = courseCode;
     this.score = score;
     this.courseUnit = courseUnit;
     this.gradeSymbol = gradeSymbol;
     this.hasError = false;
      this.errorMessage = ""; 
      
}

   public String getCourseName(){ return courseName;}
   public String getCourseCode(){ return courseCode;}
   public double getScore(){ return score;}
   public int getCourseUnit(){ return courseUnit;}
   public String getGradeSymbol(){ return gradeSymbol;}
   public boolean getHasError(){ return hasError;}
   public String getErrorMessage(){ return errorMessage;}
   public double getGradeCredit (){return gradeCredit;}
 
   public void setGradeSymbol(String gradeSymbol){this.gradeSymbol = gradeSymbol;}
   public void setGradePoint(double gradePoint){this.gradePoint = gradePoint;}
   public void setGradeCredit (double gradeCredit){this.gradeCredit = gradeCredit;}
   public void setHasError(boolean hasError){this.hasError = hasError;}
   public void setErrorMessage (String errorMessage){this.errorMessage = errorMessage;}

   @Override
   public String toString(){
    return courseCode + " | " + courseName + " | " + score + " | " + gradeSymbol + " | " + gradePoint+ " | "+gradeCredit+" | "+ hasError +" | "+errorMessage;

   }
   



}
