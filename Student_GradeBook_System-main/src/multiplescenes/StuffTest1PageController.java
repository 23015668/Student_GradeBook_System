/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.scene.control.cell.PropertyValueFactory;

public class StuffTest1PageController implements Initializable {
    @FXML
    private TableColumn<StuffTableView, String> setCourseNames;
    @FXML
    private TableColumn<StuffTableView, Integer> setTest1Marks;
    @FXML
    private TableColumn<StuffTableView, Integer> setTest2Marks;
    @FXML
    private TableColumn<StuffTableView, Integer> setAssignmentMarks;
    @FXML
    private TableColumn<StuffTableView, Integer> setSemesterMarks;
    @FXML
    private TableColumn<StuffTableView, Integer> setFinalMarks;
    @FXML
    private TableColumn<StuffTableView, Integer> setExamMarks;
    @FXML
    private TableColumn<StuffTableView, String> setResults;
    @FXML
    private Label setStudentNumber;
    @FXML
    private TextField setStudentNumberByStuff;
    @FXML
    private TextField Test1Marks;
    @FXML
    private TextField Test2Marks;
    @FXML
    private TextField AssignmentMarks;
    @FXML
    private TextField ExamMarks;
    @FXML
    private TableView<StuffTableView> tableview;

    private ObservableList<StuffTableView> list = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setCourseNames.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        setTest1Marks.setCellValueFactory(new PropertyValueFactory<>("test1Marks"));
        setTest2Marks.setCellValueFactory(new PropertyValueFactory<>("test2Marks"));
        setAssignmentMarks.setCellValueFactory(new PropertyValueFactory<>("assignmentMarks"));
        setSemesterMarks.setCellValueFactory(new PropertyValueFactory<>("semesterMarks"));
        setExamMarks.setCellValueFactory(new PropertyValueFactory<>("examMarks"));
        setFinalMarks.setCellValueFactory(new PropertyValueFactory<>("finalMarks"));
        setResults.setCellValueFactory(new PropertyValueFactory<>("results"));
    }

    @FXML
    private void handleBackButton(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("StuffPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void handleSaveButton(ActionEvent event) {
        // SQL query to commit transaction (typically not required explicitly like this)
        String query = "COMMIT;";
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            // Execute update
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "SUCCESSFUL");

            // Refresh the table view
            handleEnteredMarks(null);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    @FXML
    private void handleEnteredMarks(ActionEvent event) throws Exception {
        try {
            String studentNumber = setStudentNumberByStuff.getText();

            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            String SQL = "SELECT CourseName, Test1Marks, Test2Marks, AssignmentMarks, SemesterMarks, ExamMarks, FinalMarks, Results FROM gradedatabase.assesmenttable WHERE StudentNumber = ?;";

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = conn.prepareStatement(SQL)) {
                preparedStatement.setString(1, studentNumber);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    list.clear();
                    while (resultSet.next()) {
                        list.add(new StuffTableView(
                                resultSet.getString("CourseName"),
                                resultSet.getInt("Test1Marks"),
                                resultSet.getInt("Test2Marks"),
                                resultSet.getInt("AssignmentMarks"),
                                resultSet.getInt("SemesterMarks"),
                                resultSet.getInt("ExamMarks"),
                                resultSet.getInt("FinalMarks"),
                                resultSet.getString("Results")
                        ));
                    }
                }
            }
            tableview.setItems(list);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void updateMarks(String courseName) {
        try {
            // Retrieve and parse marks from text fields
            int test1Marks = Integer.parseInt(Test1Marks.getText());
            int test2Marks = Integer.parseInt(Test2Marks.getText());
            int assignmentMarks = Integer.parseInt(AssignmentMarks.getText());
            int semesterMarks = (test1Marks + test2Marks + assignmentMarks) / 3;
            int examMarks = Integer.parseInt(ExamMarks.getText());
            int finalMarks = (semesterMarks + examMarks) / 2;
            String results ;

            // Determine the result based on final marks
            if (finalMarks >= 75) {
                results = "PASS DISTINCTION";
            } else if ( examMarks >= 40 && finalMarks >= 40) {
                results = "PASS";
            } else if (examMarks < 40 && finalMarks >= 40 ) {
                results = "FAIL SUBMINIMUM";
            } else  
            if(examMarks <= 40 && finalMarks < 40){
                results = "FAIL";
            }
            else {
                results = "No status";
            }

            // Retrieve student number
            String studentNumber = setStudentNumberByStuff.getText();

            // SQL query to update marks for the specified student and course
            String query = "UPDATE gradedatabase.assesmenttable "
                    + "SET Test1Marks = ?, Test2Marks = ?, AssignmentMarks = ?, SemesterMarks = ?, ExamMarks = ?, FinalMarks = ?, Results = ? "
                    + "WHERE CourseName = ? AND StudentNumber = ?;";

            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
                 PreparedStatement pstmt = conn.prepareStatement(query)) {

                // Set parameters for the prepared statement
                pstmt.setInt(1, test1Marks);
                pstmt.setInt(2, test2Marks);
                pstmt.setInt(3, assignmentMarks);
                pstmt.setInt(4, semesterMarks);
                pstmt.setInt(5, examMarks);
                pstmt.setInt(6, finalMarks);
                pstmt.setString(7, results);
                pstmt.setString(8, courseName);
                pstmt.setString(9, studentNumber);

                // Execute update
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "SUCCESSFUL");

                // Clear the text fields after saving
                Test1Marks.clear();
                Test2Marks.clear();
                AssignmentMarks.clear();
                ExamMarks.clear();

                // Refresh the table view
                handleEnteredMarks(null);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter valid marks.");
        }
    }

    @FXML
    private void handleDatabaseMarks(ActionEvent event) {
        updateMarks("Database");
    }

    @FXML
    private void handleOperatingSystemMarks(ActionEvent event) {
        updateMarks("Operating_System ");
    }

    @FXML
    private void handleArtitificalMarks(ActionEvent event) {
        updateMarks("Artificial Intelligence");
    }

    @FXML
    private void handleImperativeMarks(ActionEvent event) {
        updateMarks("Imperative_Programming");
    }

    @FXML
    private void handleHCIMarks(ActionEvent event) {
        updateMarks("Human Computer Interaction");
    }

    @FXML
    private void handleRegisteredStudents(ActionEvent event) {
        
           String sql = "SELECT  studentNumber FROM gradedatabase.student;";
    
       
        try {
            // Connect to the database
           Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");

        
            PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery();

            // Store the retrieved elements in an ArrayList
            ArrayList<String> elements = new ArrayList<>();
            while (resultSet.next()) {
                elements.add(resultSet.getString("studentNumber"));  // Replace with column name
            }

            // Convert the list to a string to display in the dialog box
            StringBuilder resultString = new StringBuilder("Retrieved Elements:\n");
            for (String element : elements) {
                resultString.append(element).append("\n");
            }

            // Display the elements using JOptionPane
            JOptionPane.showMessageDialog(null, resultString.toString(), "Registered StudentNumbers", JOptionPane.QUESTION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }

