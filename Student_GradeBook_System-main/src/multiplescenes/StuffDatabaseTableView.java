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

public class StuffDatabaseTableView {
    private final SimpleIntegerProperty stuffNumber;
    private final SimpleStringProperty stuffName;
    private final SimpleIntegerProperty stuffPin;
 

    public StuffDatabaseTableView(int StuffNumber, String StuffName , int stuffPin) {
        this.stuffNumber = new SimpleIntegerProperty(StuffNumber);
        this.stuffName = new SimpleStringProperty(StuffName);
        this.stuffPin = new SimpleIntegerProperty(stuffPin);
 
    }

    public int getStuffNumber() {
        return stuffNumber.get();
    }

    public void setCourseName(int stuffnumber) {
        this.stuffNumber.set(stuffnumber);
    }

    public String getStuffName() {
        return stuffName.get();
    }

    public void setStuffName(String stuffname) {
        this.stuffName.set(stuffname);
    }

    public int getStuffPin() {
        return stuffPin.get();
    }

    public void setTest2Marks(int stuffPin) {
        this.stuffPin.set(stuffPin);
    }

    void setStuffPin(int parseInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

  
}