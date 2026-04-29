/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;



import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import static multiplescenes.LoginPageController.names;
import javax.swing.JOptionPane;

public class StudentAssementPageController implements Initializable {

    @FXML
    private TableColumn<StudentTableView, String> setCourseName;
    @FXML
    private TableColumn<StudentTableView, Integer> setTest1Marks;
    @FXML
    private TableColumn<StudentTableView, Integer> setTest2Marks;
    @FXML
    private TableColumn<StudentTableView, Integer> setAssignmentMarks;
    @FXML
    private Label setStudentName;
    @FXML
    private Label setStudentNumber;
    @FXML
    private Label setDegreeName;
    @FXML
    private TableView<StudentTableView> tableview;

    private ObservableList<StudentTableView> list = FXCollections.observableArrayList();

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            SetTableData();
        } catch (Exception ex) {
            Logger.getLogger(StudentAssementPageController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
      try {
          
           String sqlinfo = "SELECT studentNumber, Studentname,  StudentDegreeName FROM gradedatabase.student WHERE studentNumber = ?;";
    Connection conn = DriverManager.getConnection(  "jdbc:mysql://localhost:3306/gradedatabase","root","Tshifhungu12");
    PreparedStatement preparestatement = conn.prepareStatement(sqlinfo);
    
    String StudentNumber = names.get(0);
    preparestatement.setString(1, StudentNumber);
    
    ResultSet rs = preparestatement.executeQuery();
    
    // Check if the result set has at least one row
    if (rs.next()) {
        // Retrieve data by column name
        String studentNumber = rs.getString("studentNumber");
        String studentName = rs.getString("Studentname");

        String studentDegreeName = rs.getString("StudentDegreeName");
         
         
        
         setStudentName.setText(studentName);
          setStudentNumber.setText(studentNumber);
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

    @FXML
    private void handlebackbutton(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("StudentPage.fxml"));
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error!", JOptionPane.ERROR_MESSAGE, null);
        }
    }
      public void SetTableData() throws Exception {
        setCourseName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        setTest1Marks.setCellValueFactory(new PropertyValueFactory<>("test1Marks"));
        setTest2Marks.setCellValueFactory(new PropertyValueFactory<>("test2Marks"));
        setAssignmentMarks.setCellValueFactory(new PropertyValueFactory<>("assignmentMarks"));

        try {
            // Replace with your actual method of getting the student number
            String studentnumber = names.get(0);

            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            String Sql = "SELECT CourseName, Test1Marks, Test2Marks, AssignmentMarks FROM gradedatabase.assesmenttable WHERE StudentNumber = ?;";

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(Sql)) {

                prepare.setString(1, studentnumber);

                try (ResultSet results = prepare.executeQuery()) {
                    while (results.next()) {
                        list.add(new StudentTableView(
                                results.getString("CourseName"),
                                results.getInt("Test1Marks"),
                                results.getInt("Test2Marks"),
                                results.getInt("AssignmentMarks")
                        ));
                    }
                }
            }

            tableview.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   
}

