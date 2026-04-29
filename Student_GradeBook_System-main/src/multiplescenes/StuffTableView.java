/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multiplescenes;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class StuffTableView {
    private StringProperty courseName;
    private IntegerProperty test1Marks;
    private IntegerProperty test2Marks;
    private IntegerProperty assignmentMarks;
    private IntegerProperty semesterMarks;
    private IntegerProperty examMarks;
    private IntegerProperty finalMarks;
    private StringProperty Results;

    public StuffTableView(String courseName, int test1Marks, int test2Marks, int assignmentMarks, int semesterMarks, int examMarks, int finalMarks,String Results) {
        this.courseName = new SimpleStringProperty(courseName);
        this.test1Marks = new SimpleIntegerProperty(test1Marks);
        this.test2Marks = new SimpleIntegerProperty(test2Marks);
        this.assignmentMarks = new SimpleIntegerProperty(assignmentMarks);
        this.semesterMarks = new SimpleIntegerProperty(semesterMarks);
        this.examMarks = new SimpleIntegerProperty(examMarks);
        this.finalMarks = new SimpleIntegerProperty(finalMarks);
        this.Results = new SimpleStringProperty(Results);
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

    public void setSemesterMarks(int semesterMarks) {
        this.semesterMarks.set(semesterMarks);
    }

    public int getExamMarks() {
        return examMarks.get();
    }

    public void setExamMarks(int examMarks) {
        this.examMarks.set(examMarks);
    }

    public int getFinalMarks() {
        return finalMarks.get();
    }

    public void setFinalMarks(int finalMarks) {
        this.finalMarks.set(finalMarks);
    }
  
    
       public String getResults(){
        return Results.get();
       }
    
     public void setResults(String results){
       this.Results.set(results);
    }
}

 
            
            
            
            
            
            
            
            
