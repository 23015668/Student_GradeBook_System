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
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class AdminPageController implements Initializable {

    @FXML
    private ImageView setAdminImage;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleStudentDatabase(ActionEvent event)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("StudentDatabasePage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
        
    }

    @FXML
    private void handleStuffDatabase(ActionEvent event) throws Exception {
    Parent root = FXMLLoader.load(getClass().getResource("StuffDatabasePage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    
    }

    @FXML
    private void handleAssesmentDatabase(ActionEvent event)throws Exception {
         Parent root = FXMLLoader.load(getClass().getResource("AssessmentDatabasePage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    }

    @FXML
    private void handleBackButton(ActionEvent event) throws Exception{
   Parent root = FXMLLoader.load(getClass().getResource("LoginPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    
    }
    
}
