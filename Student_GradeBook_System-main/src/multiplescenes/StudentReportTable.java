package multiplescenes;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Tshifhungu jonathan
 */
public class StudentReportTable {
    


    private final SimpleStringProperty courseName;
    private final SimpleIntegerProperty SemesterMarks;
    private final SimpleIntegerProperty ExamMarks;
    private final SimpleIntegerProperty FinalMarks;
    private final SimpleStringProperty Results;

    public StudentReportTable(String courseName, int SemesterMarks, int ExamMarks, int FinalMarks, String Results) {
        this.courseName = new SimpleStringProperty(courseName);
        this.SemesterMarks = new SimpleIntegerProperty(SemesterMarks);
        this.ExamMarks = new SimpleIntegerProperty(ExamMarks);
        this.FinalMarks = new SimpleIntegerProperty(FinalMarks);
        this.Results = new SimpleStringProperty(Results);
    }

    public String getCourseName() {
        return courseName.get();
    }

    public void setCourseName(String courseName) {
        this.courseName.set(courseName);
    }

    public int getSemesterMarks() {
        return SemesterMarks.get();
    }

    public void setSemesterMarks(int SemesterMarks) {
        this.SemesterMarks.set(SemesterMarks);
    }

    public int getExamMarks() {
        return ExamMarks.get();
    }

    public void setExamMarks(int ExamMarks) {
        this.ExamMarks.set(ExamMarks);
    }

    public int getFinalMarks() {
        return FinalMarks.get();
    }

    public void setFinalMarks(int FinalMarks) {
        this.FinalMarks.set(FinalMarks);
    }
    public String getResults() {
      return Results.get();
    }
    public void setResults(String Results) {
    
       this.Results.set(Results);
    }
}
