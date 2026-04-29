/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package multiplescenes;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;


/**
 * FXML Controller class
 *
 * @author Tshifhungu jonathan
 */
public class StuffPageController implements Initializable {

    @FXML
    private Button setReturnToLogin;
    

    
    Scanner input = new Scanner(System.in);
    @FXML
    private Label setStuffID;
    @FXML
    private AnchorPane InfoAnchorPane;
    @FXML
    private Button setStudentEditInfo;
    @FXML
    private Button setAssementPage;
    @FXML
    private ImageView setStuffImage;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
    }  
    
   


    @FXML
    private void handleReturnToLogIn(ActionEvent event)throws Exception {
     
        Parent root = FXMLLoader.load(getClass().getResource("LoginPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
    
    
    }


   

    @FXML
    private void handleStudentSetInfo(ActionEvent event) throws Exception {
        
        Parent root = FXMLLoader.load(getClass().getResource("StuffEditMarks.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
    }

    @FXML
    private void handleAssementPage(ActionEvent event) throws Exception {
    
        Parent root = FXMLLoader.load(getClass().getResource("StuffTest1Page.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
    
    
    }
    
}