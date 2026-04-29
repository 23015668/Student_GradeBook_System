/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multiplescenes;

/**
 *
 * @author Tshifhungu jonathan
 */
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class AssessmentTableView {
    
     private final SimpleIntegerProperty studentNumber;
    private final SimpleStringProperty courseName;
    private final SimpleIntegerProperty test1Marks;
    private final SimpleIntegerProperty test2Marks;
    private final SimpleIntegerProperty assignmentMarks;
     private final SimpleIntegerProperty semesterMarks;
      private final SimpleIntegerProperty examMarks; 
      private final SimpleIntegerProperty finalMarks;
      
      
      

    public AssessmentTableView(int studentNumber,String courseName, int test1Marks, int test2Marks, int assignmentMarks,int SemesterMarks,int ExamMarks,int FinalMarks) {
       
          this.studentNumber = new SimpleIntegerProperty(studentNumber);
        this.courseName = new SimpleStringProperty(courseName);
        this.test1Marks = new SimpleIntegerProperty(test1Marks);
        this.test2Marks = new SimpleIntegerProperty(test2Marks);
        this.assignmentMarks = new SimpleIntegerProperty(assignmentMarks);
         this.semesterMarks = new SimpleIntegerProperty(SemesterMarks);
        this.examMarks = new SimpleIntegerProperty(ExamMarks);
        this.finalMarks = new SimpleIntegerProperty(FinalMarks);
        
        
        
    }
    public int getStudentNumber() {
        return studentNumber.get();
    }

    public void setStudentNumber(int StudentNumber) {
        this.studentNumber.set(StudentNumber);
    }
    

    public String getCourseName() {
        return courseName.get();
    }

    public void setCourseName(String courseName) {
        this.courseName.set(courseName);
    }

    public int getTest1Marks() {
        return test1Marks.get();
    }

    public void setTest1Marks(int test1Marks) {
        this.test1Marks.set(test1Marks);
    }

    public int getTest2Marks() {
        return test2Marks.get();
    }

    public void setTest2Marks(int test2Marks) {
        this.test2Marks.set(test2Marks);
    }

    public int getAssignmentMarks() {
        return assignmentMarks.get();
    }

    public void setAssignmentMarks(int assignmentMarks) {
        this.assignmentMarks.set(assignmentMarks);
    }
public int getSemesterMarks() {
        return semesterMarks.get();
    }

    public void setSemesterMarks(int SemesterMarks) {
        this.semesterMarks.set(SemesterMarks);
    }

public int getExamMarks() {
        return examMarks.get();
    }

    public void setExamMarks(int ExamMarks) {
        this.examMarks.set(ExamMarks);
    }

   public int getFinalMarks() {
        return finalMarks.get();
    }

    public void setFinalMarks(int finalMarks) {
        this.finalMarks.set(finalMarks);
    }





}



