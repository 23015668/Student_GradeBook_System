/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;

import java.net.URL;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javafx.scene.control.MenuItem;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class RegisterPageController implements Initializable {

    @FXML
    private Button SaveStudentInfo;
    @FXML
    private Button ReturnToMainPage;
    @FXML
    private TextField setStudentNames;
    @FXML
    private TextField setStudentNumber;
    @FXML
    private TextField setStudentID;
    private TextField setStudentDegree;

    @FXML
    private TextField setStudentPin;
    /**
     * Initializes the controller class.
     */
    
    
    Connection con = null;
    @FXML
    private MenuItem setDegreeName;
    @FXML
    private MenuItem setStudentSelect;
    @FXML
    private MenuItem setStuffSelect;
    @FXML
    private MenuItem setAdminSeect;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleSavedStudnetInfo(ActionEvent event) {
        
              String studentName = setStudentNames.getText();
               String studentNumber = String.valueOf(setStudentNumber.getText());
               String studentId =     String.valueOf(setStudentID.getText());      
          String studentDegreeName =  "Bsc Computer Science";
           String studentPin  =     String.valueOf(setStudentPin.getText()); 
                 
                  try{
              Class.forName("com.mysql.cj.jdbc.Driver");
              
        String sql = " INSERT INTO gradedatabase.student (`studentNumber`, `Studentname`, `StudentID`, `StudentDegreeName`, `StudentPin`)"  
	 + " VALUES ( ?, ?, ?, ?,?);";

               
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
          
       
            
             PreparedStatement preparedStatement = con.prepareStatement(sql);
             preparedStatement.setString(1,  studentNumber );
             preparedStatement.setString(2, studentName);
             preparedStatement.setString(3, studentId);
             preparedStatement.setString(4, studentDegreeName);
             preparedStatement.setString(5, studentPin);
              
             
             preparedStatement.executeUpdate();
                
              JOptionPane.showMessageDialog(null,"Successfull");
             
          }catch(Exception e){
              
           JOptionPane.showMessageDialog(null,e.getMessage());
          }
        
        
    }

    @FXML
    private void handleReturnToLoginPage(ActionEvent event) throws Exception {
     
        Parent root = FXMLLoader.load(getClass().getResource("LoginPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
    
    }

    @FXML
    private void handleStudnetNames(ActionEvent event) {
    }

    @FXML
    private void handleStudnetNumber(ActionEvent event) {
    }

    @FXML
    private void handleStudentID(ActionEvent event) {
    }

    
}
