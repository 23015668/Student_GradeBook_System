package multiplescenes;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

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
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class ForgotPasswordPageController implements Initializable {

    @FXML
    private Button returnToLoginPage;
    @FXML
    private Button SaveStudentPassword;
    @FXML
    private TextField setStudentNumber;
    @FXML
    private TextField setNewPassword;
    @FXML
    private TextField confirmPassword;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleLogInPage(ActionEvent event) throws Exception {
    
        Parent root = FXMLLoader.load(getClass().getResource("LoginPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
    
    
    }

    @FXML
    private void handleStudentPassword(ActionEvent event) {
    }

    @FXML
    private void handleStudentNumber(ActionEvent event) {
    }

    @FXML
    private void handleNewPassword(ActionEvent event) {
    }

    @FXML
    private void handleConfirmPassword(ActionEvent event) {
    }
    
}
