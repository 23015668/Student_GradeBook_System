/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML2.java to edit this template
 */
package multiplescenes;

import java.io.IOException;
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
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author Tshifhungu jonathan
 */
public class LoginPageController implements Initializable {
    
    @FXML
    private Label label;
    @FXML
    private Button button;
    @FXML
    private TextField setPasswordChoice;
    @FXML
    private TextField setTextChoice;
    @FXML
    private CheckBox setStuffCheckBox;
    @FXML
    private Hyperlink setForgotPage;
    @FXML
    private Hyperlink setRegisterPage;
    @FXML
    private CheckBox setStudentCheckBox;
    @FXML
    private ImageView setImageView;
    
    
   static  ArrayList<String> names = new ArrayList<>();
    
   @FXML
    private CheckBox setAdmincheckbox;
   
   
        
    
    @FXML
    private void handleButtonAction(ActionEvent event) throws IOException, SQLException {
      
                 Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/gradedatabase", "root", "Tshifhungu12");
    
          if(setStudentCheckBox.isSelected()  ) {
              
              
            String sql = " SELECT studentNumber, StudentPin FROM gradedatabase.student WHERE studentNumber = ? AND StudentPin = ?";
            
              PreparedStatement preparestatement = connection.prepareStatement(sql);
              
             
              
           String username= setTextChoice.getText();
            String userpin= setPasswordChoice.getText();
            
             names.add(username);
             
            
            preparestatement.setString(1, username);
            preparestatement.setString(2, userpin);
              
            ResultSet result = preparestatement.executeQuery();
            
           
               if(result.next()){
             Parent root = FXMLLoader.load(getClass().getResource("StudentPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
         stage.setScene(scene);
         stage.show();
         
            setTextChoice.clear();
            setPasswordChoice.clear();
          }
              
         
               else {
                 JOptionPane.showMessageDialog(null,"Incorrect Details try again!","Error!!" , JOptionPane.ERROR_MESSAGE);
            }
          }
          
              
          
        
              if(setStuffCheckBox.isSelected()){
                  
                   // STUFF TABLE INFROMATION
              String sql1 = " SELECT StuffNumber,StuffPin FROM gradedatabase.stuff WHERE StuffNumber = ? AND StuffPin = ? ";
          
              PreparedStatement preparestatement1 = connection.prepareStatement(sql1);
              
              
              
            String username1= setTextChoice.getText();
            String userpin2 = setPasswordChoice.getText();   
            
               if (username1.equals("234512")  && userpin2.equals("2345")){
           preparestatement1.setString(1, username1 );
           preparestatement1.setString(2, userpin2 );
          
            ResultSet result1 = preparestatement1.executeQuery();
   
                 if(result1.next()){
                       
           Parent root=FXMLLoader.load(getClass().getResource("StuffPage.fxml"));
            Scene scene = new Scene(root);
             Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
              stage.setScene(scene);
               stage.show();
                }
               }
              
            else
                 {
                 JOptionPane.showMessageDialog(null,"Incorrect Details try again!","Error!!" , JOptionPane.ERROR_MESSAGE);
           
            }
                    
    }
               if(setAdmincheckbox.isSelected()) {
                   
                     String sql = " SELECT stuffNumber, StuffPin FROM gradedatabase.stuff WHERE stuffNumber = ? AND StuffPin = ?;";
            
              PreparedStatement preparestatement = connection.prepareStatement(sql);
              
             
              
           String username= setTextChoice.getText();
            String userpin= setPasswordChoice.getText();
            
             names.add(username);
             
              if(username.equals("543210") && userpin.equals("2134")) {
          
                  preparestatement.setString(1, username);
                preparestatement.setString(2, userpin);
              
            ResultSet result = preparestatement.executeQuery();
            
           
               if(result.next()){
                     Parent root=FXMLLoader.load(getClass().getResource("AdminPage.fxml"));
                     Scene scene = new Scene(root);
                      Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
                       stage.setScene(scene);
                       stage.show();
          }
              }
         
               else {
                 JOptionPane.showMessageDialog(null,"Incorrect Details try again!","Error!!" , JOptionPane.ERROR_MESSAGE);
            }
                   
                 
      
                 
                 
                 
                 }
               
              
              
          }
    
    @Override
    public void initialize(URL url, ResourceBundle rb)  {
        // TODO
        
            setImageView.setId("univen-transparent-logo-2 ");
    }    

    @FXML
    private void handlePasswordChoice(ActionEvent event) {
    }

    @FXML
    private void handleTextChoice(ActionEvent event) {
    }

    @FXML
    private void handleStudentCheckBoxChoice(ActionEvent event) {
        
        setTextChoice.setPromptText("Enter student Number");
        setPasswordChoice.setPromptText("Enter student Pin");
    }

    @FXML
    private void handleStuffCheckBox(ActionEvent event) {
        
          setTextChoice.setPromptText("Enter Staff Number");
        setPasswordChoice.setPromptText("Enter Password");
    }


    @FXML
    private void handleForgotPasswordChoice(ActionEvent event) throws Exception{
    
      Parent root = FXMLLoader.load(getClass().getResource("ForgotPasswordPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    }

    @FXML
    private void handleRegisterPage(ActionEvent event) throws Exception {
         
        
        Parent root = FXMLLoader.load(getClass().getResource("RegisterPage.fxml"));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         stage.show();
    }

    @FXML
    private void handleadmincheckbox(ActionEvent event) {
        
         setTextChoice.setPromptText("Enter Admin Number");
        setPasswordChoice.setPromptText("Enter Admin pass");
    }
    
}
