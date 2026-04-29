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
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import static multiplescenes.LoginPageController.names;

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class StuffDatabasePageController implements Initializable {

    @FXML
    private TableColumn<StuffDatabaseTableView, Integer> StuffNumber;
    @FXML
    private TableColumn<StuffDatabaseTableView, String> setStuffName;
    @FXML
    private TableColumn<StuffDatabaseTableView, Integer> setStuffPin;
    
     @FXML
    private TableView<StuffDatabaseTableView> tableview;
     
    

         private ObservableList<StuffDatabaseTableView> list = FXCollections.observableArrayList();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        try{
          SetTableData();
          tableview.setEditable(true);
           
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    @FXML
    private void handleBackButton(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("AdminPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    }

    @FXML
    private void handleEditButton(ActionEvent event) {
    // Get the selected item from the table view
    StuffDatabaseTableView selectedItem = tableview.getSelectionModel().getSelectedItem();

    if (selectedItem == null) {
        JOptionPane.showMessageDialog(null, "Please select a row to edit.");
        return;
    }

    // Create a custom dialog for editing
    Dialog<ButtonType> dialog = new Dialog<>();
    dialog.setTitle("Edit Row");
    dialog.setHeaderText("Edit details for Stuff Number " + selectedItem.getStuffNumber());

    // Create the dialog's content
    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
 

    TextField stuffNameField = new TextField(selectedItem.getStuffName());
    TextField stuffPinField = new TextField(String.valueOf(selectedItem.getStuffPin()));

    grid.add(new Label("Stuff Name:"), 0, 0);
    grid.add(stuffNameField, 1, 0);
    grid.add(new Label("Stuff Pin:"), 0, 1);
    grid.add(stuffPinField, 1, 1);

    dialog.getDialogPane().setContent(grid);

    // Add buttons
    ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
    ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
    dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, cancelButtonType);

    // Handle dialog result
    Optional<ButtonType> result = dialog.showAndWait();
    if (result.isPresent() && result.get() == saveButtonType) {
        // Update the selected item
        selectedItem.setStuffName(stuffNameField.getText());
        selectedItem.setStuffPin(Integer.parseInt(stuffPinField.getText()));

        // Update the database
        try {
            String SQL = "UPDATE stuff SET stuffName=?, stuffPin=? WHERE stuffNumber=?";
            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(SQL)) {
                prepare.setString(1, selectedItem.getStuffName());
                prepare.setInt(2, selectedItem.getStuffPin());
                prepare.setInt(3, selectedItem.getStuffNumber());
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
    StuffDatabaseTableView selectedItem = tableview.getSelectionModel().getSelectedItem();

    if (selectedItem == null) {
        JOptionPane.showMessageDialog(null, "Please select a row to delete.");
        return;
    }

    // Confirm deletion
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Confirm Deletion");
    alert.setHeaderText("Are you sure you want to delete this stuff?");
    alert.setContentText("Stuff Number: " + selectedItem.getStuffNumber());

    Optional<ButtonType> result = alert.showAndWait();
    if (result.isPresent() && result.get() == ButtonType.OK) {
        // Delete from the database
        try {
            String SQL = "DELETE FROM stuff WHERE stuffNumber=?";
            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(SQL)) {
                prepare.setInt(1, selectedItem.getStuffNumber());
                prepare.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Remove from the TableView
        list.remove(selectedItem);
    }
    }
    
    public void SetTableData() throws Exception {
        
         StuffNumber.setCellValueFactory(new PropertyValueFactory<>("stuffNumber"));
         setStuffName.setCellValueFactory(new PropertyValueFactory<>("stuffName"));
        setStuffPin.setCellValueFactory(new PropertyValueFactory<>("stuffPin"));
      
        

        try {
            // Replace with your actual method of getting the student number
        

            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3306/gradedatabase";
            String USER = "root";
            String PASSWORD = "Tshifhungu12";
            String Sql = "SELECT * FROM gradedatabase.stuff;";

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement prepare = conn.prepareStatement(Sql)) {

                

                try (ResultSet results = prepare.executeQuery()) {
                    while (results.next()) {
                        list.add(new StuffDatabaseTableView(
                                 results.getInt("stuffNumber"),
                                results.getString("stuffName"),
                                results.getInt("stuffPin")
                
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