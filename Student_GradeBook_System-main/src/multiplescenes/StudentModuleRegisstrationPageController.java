/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import java.sql.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import static multiplescenes.LoginPageController.names;
import javax.swing.JOptionPane;


/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class StudentModuleRegisstrationPageController implements Initializable {

    @FXML
    private Button setSaveButton;
    @FXML
    private CheckBox setDatabaseCheckbox;
    @FXML
    private CheckBox setOScheckbox;
    @FXML
    private CheckBox setHCIcheckBox;
    @FXML
    private CheckBox setAIcheckBox;
    @FXML
    private CheckBox setImperativecheckbox;
    
    @FXML
    private Label setGivenCredits;
  
    Connection conn ;
    PreparedStatement preparestatement;
           
           int Credit_Decrement = 5;
 

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
      
                  String value_Decremented = String.valueOf(Credit_Decrement);
                  setGivenCredits.setText(value_Decremented);
         }    


    @FXML
    private void handlebackbutton(ActionEvent event)throws Exception {
       
        Parent root=FXMLLoader.load(getClass().getResource("StudentPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
         
         
        
        
    }

    @FXML
    private void handlesavebuttom(ActionEvent event) {
         
      
       
                  JOptionPane.showMessageDialog(null, "Successfully Saved!","Success", JOptionPane.QUESTION_MESSAGE, null);
                 
         
    }
        
   @FXML
private void handleDatabaseCheckBox(ActionEvent event) throws Exception {

    String studentNumber = names.get(0);
    String tablename1 = "Database";

    String checkSql = "SELECT COUNT(*) FROM gradedatabase.assesmenttable WHERE StudentNumber = ? AND CourseName = ?";

    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
        preparestatement = conn.prepareStatement(checkSql);

        preparestatement.setString(1, studentNumber);
        preparestatement.setString(2, tablename1);

        ResultSet resultSet = preparestatement.executeQuery();
        resultSet.next();

        int count = resultSet.getInt(1);

        if (count > 0) {
            JOptionPane.showMessageDialog(null, "You have already selected this checkbox.", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String sql_table_creation = "INSERT INTO gradedatabase.assesmenttable(StudentNumber,CourseName, Test1Marks,Test2Marks,AssignmentMarks,SemesterMarks,ExamMarks,FinalMarks)"
                    + "VALUES(? ,?,NULL,NULL,NULL,NULL,NULL,NULL);";

            preparestatement = conn.prepareStatement(sql_table_creation);

            preparestatement.setString(1, studentNumber);
            preparestatement.setString(2, tablename1);
            preparestatement.execute();

            --Credit_Decrement;
            String value_Decremented = String.valueOf(Credit_Decrement);
            setGivenCredits.setText(value_Decremented);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
    } finally {
        if (preparestatement != null) preparestatement.close();
        if (conn != null) conn.close();
    }
}


    @FXML
    private void handleOScheckBox(ActionEvent event) throws Exception {

    String tablename2 = "Operating_System ";
    String studentNumber = names.get(0);

    String checkSql = "SELECT COUNT(*) FROM gradedatabase.assesmenttable WHERE StudentNumber = ? AND CourseName = ?";

    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
        preparestatement = conn.prepareStatement(checkSql);

        preparestatement.setString(1, studentNumber);
        preparestatement.setString(2, tablename2);

        ResultSet resultSet = preparestatement.executeQuery();
        resultSet.next();

        int count = resultSet.getInt(1);

        if (count > 0) {
            // Show a dialog box if the checkbox has already been selected
            JOptionPane.showMessageDialog(null, "You have already selected this checkbox.", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String sql_table_creation = "INSERT INTO gradedatabase.assesmenttable(StudentNumber,CourseName, Test1Marks,Test2Marks,AssignmentMarks,SemesterMarks,ExamMarks,FinalMarks)"
                    + "VALUES(? ,?,NULL,NULL,NULL,NULL,NULL,NULL);";

            preparestatement = conn.prepareStatement(sql_table_creation);

            preparestatement.setString(1, studentNumber);
            preparestatement.setString(2, tablename2);
            preparestatement.execute();

            --Credit_Decrement;
            String value_Decremented1 = String.valueOf(Credit_Decrement);
            setGivenCredits.setText(value_Decremented1);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
    } finally {
        if (preparestatement != null) preparestatement.close();
        if (conn != null) conn.close();
    }
}

@FXML
private void handleHCIcheckbox(ActionEvent event) throws Exception {

    String tablename3 = "Human Computer Interaction";
    String studentNumber = names.get(0);

    String checkSql = "SELECT COUNT(*) FROM gradedatabase.assesmenttable WHERE StudentNumber = ? AND CourseName = ?";

    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
        preparestatement = conn.prepareStatement(checkSql);

        preparestatement.setString(1, studentNumber);
        preparestatement.setString(2, tablename3);

        ResultSet resultSet = preparestatement.executeQuery();
        resultSet.next();

        int count = resultSet.getInt(1);

        if (count > 0) {
            JOptionPane.showMessageDialog(null, "You have already selected this checkbox.", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String sql_table_creation = "INSERT INTO gradedatabase.assesmenttable(StudentNumber,CourseName, Test1Marks,Test2Marks,AssignmentMarks,SemesterMarks,ExamMarks,FinalMarks)"
                    + "VALUES(? ,?,NULL,NULL,NULL,NULL,NULL,NULL);";

            preparestatement = conn.prepareStatement(sql_table_creation);

            preparestatement.setString(1, studentNumber);
            preparestatement.setString(2, tablename3);
            preparestatement.execute();

            --Credit_Decrement;
            String value_Decremented2 = String.valueOf(Credit_Decrement);
            setGivenCredits.setText(value_Decremented2);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
    } finally {
        if (preparestatement != null) preparestatement.close();
        if (conn != null) conn.close();
    }
}
   
  @FXML
private void handleAIcheckbox(ActionEvent event) throws Exception {

    String tablename4 = "Artificial Intelligence";
    String studentNumber = names.get(0);

    String checkSql = "SELECT COUNT(*) FROM gradedatabase.assesmenttable WHERE StudentNumber = ? AND CourseName = ?";

    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
        preparestatement = conn.prepareStatement(checkSql);

        preparestatement.setString(1, studentNumber);
        preparestatement.setString(2, tablename4);

        ResultSet resultSet = preparestatement.executeQuery();
        resultSet.next();

        int count = resultSet.getInt(1);

        if (count > 0) {
            JOptionPane.showMessageDialog(null, "You have already selected this checkbox.", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String sql_table_creation = "INSERT INTO gradedatabase.assesmenttable(StudentNumber,CourseName, Test1Marks,Test2Marks,AssignmentMarks,SemesterMarks,ExamMarks,FinalMarks)"
                    + "VALUES(? ,?,NULL,NULL,NULL,NULL,NULL,NULL);";

            preparestatement = conn.prepareStatement(sql_table_creation);

            preparestatement.setString(1, studentNumber);
            preparestatement.setString(2, tablename4);
            preparestatement.execute();

            --Credit_Decrement;
            String value_Decremented3 = String.valueOf(Credit_Decrement);
            setGivenCredits.setText(value_Decremented3);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
    } finally {
        if (preparestatement != null) preparestatement.close();
        if (conn != null) conn.close();
    }
}
   
  @FXML
private void handleimperativecheckbx(ActionEvent event) throws Exception {

    String tablename5 = "Imperative_Programming";
    String studentNumber = names.get(0);

    String checkSql = "SELECT COUNT(*) FROM gradedatabase.assesmenttable WHERE StudentNumber = ? AND CourseName = ?";

    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
        preparestatement = conn.prepareStatement(checkSql);

        preparestatement.setString(1, studentNumber);
        preparestatement.setString(2, tablename5);

        ResultSet resultSet = preparestatement.executeQuery();
        resultSet.next();

        int count = resultSet.getInt(1);

        if (count > 0) {
            JOptionPane.showMessageDialog(null, "You have already selected this checkbox.", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            String sql_table_creation = "INSERT INTO gradedatabase.assesmenttable(StudentNumber,CourseName, Test1Marks,Test2Marks,AssignmentMarks,SemesterMarks,ExamMarks,FinalMarks)"
                    + "VALUES(? ,?,NULL,NULL,NULL,NULL,NULL,NULL);";

            preparestatement = conn.prepareStatement(sql_table_creation);

            preparestatement.setString(1, studentNumber);
            preparestatement.setString(2, tablename5);
            preparestatement.execute();

            --Credit_Decrement;
            String value_Decremented4 = String.valueOf(Credit_Decrement);
            setGivenCredits.setText(value_Decremented4);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
    } finally {
        if (preparestatement != null) preparestatement.close();
        if (conn != null) conn.close();
    }
}

                 
                     
                
    

    
                 
        
        
    }

   