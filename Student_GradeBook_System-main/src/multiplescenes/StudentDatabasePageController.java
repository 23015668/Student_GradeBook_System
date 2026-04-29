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
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 * @author Tshifhungu Jonathan
 */
public class StudentDatabasePageController implements Initializable {

    @FXML
    private TableColumn<StudentDatabaseTableView, Integer> setStudentNumber;
    @FXML
    private TableColumn<StudentDatabaseTableView, String> setStudentName;
    @FXML
    private TableColumn<StudentDatabaseTableView, Integer> setStudentID;
    @FXML
    private TableColumn<StudentDatabaseTableView, String> setDegreeName;
    @FXML
    private TableColumn<StudentDatabaseTableView, Integer> setStudentPin;
    
    @FXML
    private TableView<StudentDatabaseTableView> tableview;
    
    private ObservableList<StudentDatabaseTableView> list = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            SetTableData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    @FXML
    private void handleEditRow(ActionEvent event) {
        StudentDatabaseTableView selectedItem = tableview.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            JOptionPane.showMessageDialog(null, "Please select a row to edit.");
            return;
        }

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Edit Row");
        dialog.setHeaderText("Edit details for Student Number " + selectedItem.getStudentNumber());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField studentNameField = new TextField(selectedItem.getStudentName());
        TextField studentIDField = new TextField(String.valueOf(selectedItem.getStudentID()));
        TextField degreeNameField = new TextField(selectedItem.getStudentDegreeName());
        TextField studentPinField = new TextField(String.valueOf(selectedItem.getStudentPin()));

        grid.add(new Label("Student Name:"), 0, 0);
        grid.add(studentNameField, 1, 0);
        grid.add(new Label("Student ID:"), 0, 1);
        grid.add(studentIDField, 1, 1);
        grid.add(new Label("Degree Name:"), 0, 2);
        grid.add(degreeNameField, 1, 2);
        grid.add(new Label("Student Pin:"), 0, 3);
        grid.add(studentPinField, 1, 3);

        dialog.getDialogPane().setContent(grid);

        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, cancelButtonType);

        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent() && result.get() == saveButtonType) {
            selectedItem.setStudentName(studentNameField.getText());
            selectedItem.setStudentID(Integer.parseInt(studentIDField.getText()));
            selectedItem.setStudentDegreeName(degreeNameField.getText());
            selectedItem.setStudentPin(Integer.parseInt(studentPinField.getText()));

            try {
                String SQL = "UPDATE student SET studentName=?, studentID=?, studentDegreeName=?, studentPin=? WHERE studentNumber=?";
                Class.forName("com.mysql.cj.jdbc.Driver");
                String URL = "jdbc:mysql://localhost:3306/gradedatabase";
                String USER = "root";
                String PASSWORD = "Tshifhungu12";
                try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                     PreparedStatement prepare = conn.prepareStatement(SQL)) {
                    prepare.setString(1, selectedItem.getStudentName());
                    prepare.setInt(2, selectedItem.getStudentID());
                    prepare.setString(3, selectedItem.getStudentDegreeName());
                    prepare.setInt(4, selectedItem.getStudentPin());
                    prepare.setInt(5, selectedItem.getStudentNumber());
                    prepare.executeUpdate();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            tableview.refresh();
        }
    }

    @FXML
    private void handleRemoveButton(ActionEvent event) {
        StudentDatabaseTableView selectedItem = tableview.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            JOptionPane.showMessageDialog(null, "Please select a row to delete.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
        alert.setHeaderText("Are you sure you want to delete this student?");
        alert.setContentText("Student Number: " + selectedItem.getStudentNumber());

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                String SQL = "DELETE FROM student WHERE studentNumber=?";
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

            list.remove(selectedItem);
        }
    }

    @FXML
    private void handleBackButton(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("AdminPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    public void SetTableData() throws Exception {
        setStudentNumber.setCellValueFactory(new PropertyValueFactory<>("studentNumber"));
        setStudentName.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        setStudentID.setCellValueFactory(new PropertyValueFactory<>("studentID"));
        setDegreeName.setCellValueFactory(new PropertyValueFactory<>("studentDegreeName"));
        setStudentPin.setCellValueFactory(new PropertyValueFactory<>("studentPin"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            String Sql = "SELECT * FROM student;";

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(Sql);
                 ResultSet results = prepare.executeQuery()) {

                while (results.next()) {
                    list.add(new StudentDatabaseTableView(
                        results.getInt("studentNumber"),
                        results.getString("studentName"),
                        results.getInt("studentID"),
                        results.getString("studentDegreeName"),
                        results.getInt("studentPin")
                    ));
                }
            }

            tableview.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
