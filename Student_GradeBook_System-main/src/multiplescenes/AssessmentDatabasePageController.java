/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;

import java.awt.Insets;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import static multiplescenes.LoginPageController.names;

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class AssessmentDatabasePageController implements Initializable {

    @FXML
    private TableColumn<AssessmentTableView, Integer> setStudentNumber;
    @FXML
    private TableColumn<AssessmentTableView, String> setCourseName;
    @FXML
    private TableColumn<AssessmentTableView, Integer> setTest1Marks;
    @FXML
    private TableColumn<AssessmentTableView, Integer> setTest2Marks;
    @FXML
    private TableColumn<AssessmentTableView, Integer> setAssignemtMarks;
    @FXML
    private TableColumn<AssessmentTableView, Integer> setSemesterMarks;
    @FXML
    private TableColumn<AssessmentTableView, Integer> setExamMarks;
    @FXML
    private TableColumn<AssessmentTableView, Integer> setFinalMarks;
  
     @FXML
    private TableView<AssessmentTableView> tableview;
     
     
    private ObservableList<AssessmentTableView> list = FXCollections.observableArrayList();
 
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        try{
            
            SetTableData();
        }
        catch(Exception e){
        
           JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }    

    @FXML
    private void handleBackButton(ActionEvent event) throws Exception{
         Parent root = FXMLLoader.load(getClass().getResource("AdminPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    
    }

    @FXML
    private void handleEditButton(ActionEvent event) {
        // Get the selected item from the table view
    AssessmentTableView selectedItem = tableview.getSelectionModel().getSelectedItem();

    if (selectedItem == null) {
        JOptionPane.showMessageDialog(null, "Please select a row to edit.");
        return;
    }

    // Create a custom dialog for editing
    Dialog<ButtonType> dialog = new Dialog<>();
    dialog.setTitle("Edit Row");
    dialog.setHeaderText("Edit details for Student Number " + selectedItem.getStudentNumber());

    // Create the dialog's content
    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
   
 
    TextField courseNameField = new TextField(selectedItem.getCourseName());
    TextField test1MarksField = new TextField(String.valueOf(selectedItem.getTest1Marks()));
    TextField test2MarksField = new TextField(String.valueOf(selectedItem.getTest2Marks()));
    TextField assignmentMarksField = new TextField(String.valueOf(selectedItem.getAssignmentMarks()));
    TextField semesterMarksField = new TextField(String.valueOf(selectedItem.getSemesterMarks()));
    TextField examMarksField = new TextField(String.valueOf(selectedItem.getExamMarks()));
    TextField finalMarksField = new TextField(String.valueOf(selectedItem.getFinalMarks()));
         
        
    grid.add(new Label("Course Name:"), 0, 0);
    grid.add(courseNameField, 1, 0);
    grid.add(new Label("Test 1 Marks:"), 0, 1);
    grid.add(test1MarksField, 1, 1);
    grid.add(new Label("Test 2 Marks:"), 0, 2);
    grid.add(test2MarksField, 1, 2);
    grid.add(new Label("Assignment Marks:"), 0, 3);
    grid.add(assignmentMarksField, 1, 3);
    grid.add(new Label("Semester Marks:"), 0, 4);
    grid.add(semesterMarksField, 1, 4);
    grid.add(new Label("Exam Marks:"), 0, 5);
    grid.add(examMarksField, 1, 5);
    grid.add(new Label("Final Marks:"), 0, 6);
    grid.add(finalMarksField, 1, 6);
       
    dialog.getDialogPane().setContent(grid);

    // Add buttons
    ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
    ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
    dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, cancelButtonType);

    // Handle dialog result
    Optional<ButtonType> result = dialog.showAndWait();
    if (result.isPresent() && result.get() == saveButtonType) {
        // Update the selected item
        selectedItem.setCourseName(courseNameField.getText());
        selectedItem.setTest1Marks(Integer.parseInt(test1MarksField.getText()));
        selectedItem.setTest2Marks(Integer.parseInt(test2MarksField.getText()));
        selectedItem.setAssignmentMarks(Integer.parseInt(assignmentMarksField.getText()));
        selectedItem.setSemesterMarks(Integer.parseInt(semesterMarksField.getText()));
        selectedItem.setExamMarks(Integer.parseInt(examMarksField.getText()));
        selectedItem.setFinalMarks(Integer.parseInt(finalMarksField.getText()));

        // Update the database
        try {
            String SQL = "UPDATE assesmenttable SET CourseName=?, Test1Marks=?, Test2Marks=?, AssignmentMarks=?, SemesterMarks=?, ExamMarks=?, FinalMarks=? WHERE StudentNumber=?";
            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(SQL)) {
                prepare.setString(1, selectedItem.getCourseName());
                prepare.setInt(2, selectedItem.getTest1Marks());
                prepare.setInt(3, selectedItem.getTest2Marks());
                prepare.setInt(4, selectedItem.getAssignmentMarks());
                prepare.setInt(5, selectedItem.getSemesterMarks());
                prepare.setInt(6, selectedItem.getExamMarks());
                prepare.setInt(7, selectedItem.getFinalMarks());
                prepare.setInt(8, selectedItem.getStudentNumber());
                prepare.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Refresh the TableView
        tableview.refresh();
    }
    }

    @FXML
    private void handleDeleteButton(ActionEvent event) {
         // Get the selected item from the table view
    AssessmentTableView selectedItem = tableview.getSelectionModel().getSelectedItem();

    if (selectedItem == null) {
        JOptionPane.showMessageDialog(null, "Please select a row to delete.");
        return;
    }

    // Confirm deletion
    int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this row?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
    if (confirmation == JOptionPane.YES_OPTION) {
        // Remove from the database
        try {
            String SQL = "DELETE FROM assesmenttable WHERE StudentNumber=?";
            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(SQL)) {
                prepare.setInt(1, selectedItem.getStudentNumber());
                prepare.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Remove from TableView
        list.remove(selectedItem);
    }
    }
    
    public void SetTableData() throws Exception {
        
         setStudentNumber.setCellValueFactory(new PropertyValueFactory<>("studentNumber"));
        setCourseName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        setTest1Marks.setCellValueFactory(new PropertyValueFactory<>("test1Marks"));
        setTest2Marks.setCellValueFactory(new PropertyValueFactory<>("test2Marks"));
        setAssignemtMarks.setCellValueFactory(new PropertyValueFactory<>("assignmentMarks"));
        setSemesterMarks.setCellValueFactory(new PropertyValueFactory<>("semesterMarks"));
        setExamMarks.setCellValueFactory(new PropertyValueFactory<>("examMarks"));
        setFinalMarks.setCellValueFactory(new PropertyValueFactory<>("finalMarks"));
        

        try {
            // Replace with your actual method of getting the student number
            String studentnumber = String.valueOf(23011743);
                    //names.get(0);

            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            String Sql = "SELECT StudentNumber,CourseName, Test1Marks, Test2Marks, AssignmentMarks,SemesterMarks,ExamMarks,FinalMarks FROM gradedatabase.assesmenttable ;";

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(Sql)) {

                //prepare.setString(1, studentnumber);

                try (ResultSet results = prepare.executeQuery()) {
                    while (results.next()) {
                        list.add(new AssessmentTableView(
                                 results.getInt("studentNumber"),
                                results.getString("courseName"),
                                results.getInt("test1Marks"),
                                results.getInt("test2Marks"),
                                results.getInt("assignmentMarks"),
                                 results.getInt("semesterMarks"),
                                 results.getInt("examMarks"),
                                 results.getInt("finalMarks")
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
