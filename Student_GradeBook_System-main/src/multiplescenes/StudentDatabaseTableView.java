/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multiplescenes;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class StudentDatabaseTableView {
    
    private final SimpleIntegerProperty studentNumber;
    private final SimpleStringProperty studentName;
    private final SimpleIntegerProperty studentID;
    private final SimpleStringProperty studentDegreeName;
    private final SimpleIntegerProperty studentPin;

    public StudentDatabaseTableView(int studentNumber, String studentName, int studentID, String studentDegreeName, int studentPin) {
        this.studentNumber = new SimpleIntegerProperty(studentNumber);
        this.studentName = new SimpleStringProperty(studentName);
        this.studentID = new SimpleIntegerProperty(studentID);
        this.studentDegreeName = new SimpleStringProperty(studentDegreeName);
        this.studentPin = new SimpleIntegerProperty(studentPin);
    }

    public int getStudentNumber() {
        return studentNumber.get();
    }

    public void setStudentNumber(int studentNumber) {
        this.studentNumber.set(studentNumber);
    }

    public String getStudentName() {
        return studentName.get();
    }

    public void setStudentName(String studentName) {
        this.studentName.set(studentName);
    }

    public int getStudentID() {
        return studentID.get();
    }

    public void setStudentID(int studentID) {
        this.studentID.set(studentID);
    }

    public String getStudentDegreeName() {
        return studentDegreeName.get();
    }

    public void setStudentDegreeName(String studentDegreeName) {
        this.studentDegreeName.set(studentDegreeName);
    }

    public int getStudentPin() {
        return studentPin.get();
    }

    public void setStudentPin(int studentPin) {
        this.studentPin.set(studentPin);
    }
}
