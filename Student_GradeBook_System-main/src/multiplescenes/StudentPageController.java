/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import java.util.Scanner;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import java.sql.*;
import javafx.scene.image.ImageView;
import javax.swing.JOptionPane;
import static multiplescenes.LoginPageController.names;


 

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class StudentPageController implements Initializable{
    
     
  
    
    @FXML
    private Button setReturnButton;
    @FXML
    private Label setLabelName;
    @FXML
    private Label setLabelStudentNo;
    @FXML
    private Label setStudentID;
    @FXML
    private Label setDegreeName;
    @FXML
    private AnchorPane setAssement;
    @FXML
    private Button setAssesmentReport;
    @FXML
    private Button setReportButton;
    @FXML
    private Button setRegistration;
    @FXML
    private AnchorPane setStudentimage;
    @FXML
    private ImageView setStudentImage;

   public  void UpdateUserDetail() {
         String StudentNumber = names.get(0);
     
        String sqlinfo = "SELECT studentNumber, Studentname, StudentID, StudentDegreeName FROM gradedatabase.student WHERE studentNumber = ?;";

try {
    Connection conn = DriverManager.getConnection(  "jdbc:mysql://localhost:3306/gradedatabase","root","Tshifhungu12");
    PreparedStatement preparestatement = conn.prepareStatement(sqlinfo);
    
    preparestatement.setString(1, StudentNumber);
    
    ResultSet rs = preparestatement.executeQuery();
    
    // Check if the result set has at least one row
    if (rs.next()) {
        // Retrieve data by column name
        String studentNumber = rs.getString("studentNumber");
        String studentName = rs.getString("Studentname");
        int studentID = rs.getInt("StudentID");
        String studentDegreeName = rs.getString("StudentDegreeName");
         
         String StudentID = String.valueOf(studentID);
        
         setLabelName.setText(studentName);
          setLabelStudentNo.setText(studentNumber);
           setStudentID.setText(StudentID);
           setDegreeName.setText(studentDegreeName);
      
    } else {
        System.out.println("No student found with the given student number.");
    }
    
    rs.close();
    preparestatement.close();
    conn.close();
} catch (SQLException e) {
    JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
}

   }
        
     
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb)  {
        // TODO
        
              UpdateUserDetail();
        
        
    }  
     
    
  @FXML
    private void handleReturnMenuButton(ActionEvent event)throws Exception {
       
        Parent root = FXMLLoader.load(getClass().getResource("LoginPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
         
               
         
    }
    
    

    @FXML
    private void handleAssementButton(ActionEvent event)throws Exception {
       
        Parent root = FXMLLoader.load(getClass().getResource("StudentAssementPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();

        
        
    }
    public static void getdata(){
    
    // Initialize student info (hardcoded)
     
       
    }   
    
    
    @FXML
    private void handleReportButton(ActionEvent event) throws Exception {
       
        Parent root = FXMLLoader.load(getClass().getResource("StudentReportPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
        
        
    }

    @FXML
    private void handleRegistrationButton(ActionEvent event) throws Exception {
        
        Parent root = FXMLLoader.load(getClass().getResource("StudentModuleRegisstrationPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
        
    }

    @FXML
    private void handleAssementButton(MouseEvent event) {
    }

    
    }

  
  

        
    

   
    

    
    
    
