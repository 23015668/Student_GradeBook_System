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
import static java.util.Collections.list;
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
import javax.swing.JOptionPane;
import static multiplescenes.LoginPageController.names;

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class StudentReportPageController implements Initializable {

    @FXML
    private TableColumn<StudentReportTable, String> setCourseName;
    @FXML
    private TableColumn<StudentReportTable, Integer> setSemesterMarks;
    @FXML
    private TableColumn<StudentReportTable, Integer> setExamMarks;
    @FXML
    private TableColumn<StudentReportTable, Integer> setFinalMarks;
    @FXML
    private TableColumn<StudentReportTable, String> setResults;
    @FXML
    private Label setStudentName;
    @FXML
    private Label setStudentNumber;
    @FXML
    private Label setDegreeName;
    
     @FXML
    private TableView<StudentReportTable> tableview;

    private ObservableList<StudentReportTable> list = FXCollections.observableArrayList();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
         try {
            SetTableData();
        } catch (Exception ex) {
            Logger.getLogger(StudentAssementPageController.class.getName()).log(Level.SEVERE, null, ex);
        }
                 String sqlinfo = "SELECT studentNumber, Studentname, StudentID, StudentDegreeName FROM gradedatabase.student WHERE studentNumber = ?;";

try {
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
        int studentID = rs.getInt("StudentID");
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

         
        // TODO
    }    

    @FXML
    private void handlebackbutton(ActionEvent event) throws Exception{
        
            Parent root = FXMLLoader.load(getClass().getResource("StudentPage.fxml"));
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
    }
    
     public void SetTableData() throws Exception {
        setCourseName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        setSemesterMarks.setCellValueFactory(new PropertyValueFactory<>("SemesterMarks"));
        setExamMarks.setCellValueFactory(new PropertyValueFactory<>("ExamMarks"));
        setFinalMarks.setCellValueFactory(new PropertyValueFactory<>("FinalMarks"));
        setResults.setCellValueFactory(new PropertyValueFactory<>("Results"));

        try {
            // Replace with your actual method of getting the student number
            String studentnumber = names.get(0);

            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            String Sql = "SELECT CourseName, SemesterMarks, ExamMarks, FinalMarks,Results FROM gradedatabase.assesmenttable WHERE StudentNumber = ?;";

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(Sql)) {

                prepare.setString(1, studentnumber);

                try (ResultSet results = prepare.executeQuery()) {
                    while (results.next()) {
                        list.add(new StudentReportTable(
                                results.getString("CourseName"),
                                results.getInt("SemesterMarks"),
                                results.getInt("ExamMarks"),
                                results.getInt("FinalMarks"),
                                results.getString("Results")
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
