/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controller;

import static controller.AddProductMenuController.isStringDouble;
import static controller.AddProductMenuController.isStringEmpty;
import static controller.AddProductMenuController.isStringInteger;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import model.InHouse;
import model.Inventory;
import model.Outsourced;
import model.Part;

/**
 * FXML Controller class Modify Part that allows you to modify selected parts .
 *
 * @author kalfo
 */
public class ModifyPartMenuController implements Initializable {
    
    Stage stage;
    Parent scene;
    
    
    private Part selectedPart;
    
    @FXML
    private AnchorPane pane;
    
    
    @FXML
    private RadioButton partInHouseRB;
    @FXML
    private RadioButton partOutsourcedRB;
    
    
    @FXML
    private TextField partIDField;
    @FXML
    private TextField partNameField;
    @FXML
    private TextField partInventoryField;
    @FXML
    private TextField partPriceCostField;
    @FXML
    private TextField partMachienIDField;
    @FXML
    private TextField partMaxField;
    @FXML
    private TextField partMinField;
    
    @FXML
    private Label textIdMachienIdCompanyName;
    
    @FXML
    private void onActionPartIdField(ActionEvent event) {
    }

    @FXML
    private void onActionNameField(ActionEvent event) {
    }

    @FXML
    private void onActionInventoryField(ActionEvent event) {
    }

    @FXML
    private void onActionPriceCostField(ActionEvent event) {
    }

    @FXML
    private void onActionMachienIdField(ActionEvent event) {
    }

    @FXML
    private void onActionMaxField(ActionEvent event) {
    }

    @FXML
    private void onActionMinField(ActionEvent event) {
    }
    /**
    * My on action in house radio button toggles between inHouse and Outsourced switching the Text lable for each to 
    * machienId or Company name respectivly. 
    * @param event 
    */
   

    @FXML
    private void onActionInHouseRB(ActionEvent event) {
        
        if(partInHouseRB.isSelected())
            textIdMachienIdCompanyName.setText("Machien ID");
        else
            textIdMachienIdCompanyName.setText("Company Name");
        
    }

    /**
     * My onAction Outsourced radio button toggles between Outsourced and Inhouse switching the text lable 
     * for each to Company Name or Machien ID respectivly
     * @param event 
     */
    @FXML
    private void onActionOutsourcedRB(ActionEvent event) {
        
         if(partOutsourcedRB.isSelected())
            textIdMachienIdCompanyName.setText("Company Name");
        else
            textIdMachienIdCompanyName.setText("Machien ID");
        
    }
    /**
     * My onAction save part button when clicked runs through the veriouse exceptions and null pointers that 
     * can happen when inputting data in the wrong fields. i check to see when saving a part if 
     * the logic is correct and then i add the part to my Inventory.
     * @param event
     * @throws IOException 
     */
    /**
     * RUNTIME ERROR: a runtime error i had was setting up my if statments to get the correct value windows to show up.
     * before i saved the product. i was having an issue with inventory being less than the minimum or Min being more than Max
     * i fixed this by setting up multiple If checks with corrisponding alerts that call out to each field when it needs to be changed.
     * @param event
     * @throws IOException 
     */

    @FXML
    private void onActionAddPartSaveBtn(ActionEvent event) throws IOException {
     
        
        
        try
         {
           
             if(!(isStringEmpty(partNameField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Part Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Must provide a Name for your Product");
            alert.showAndWait();
            return;
             }
             
            if(!(isStringInteger(partInventoryField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Part Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Inventory is not an Integer");
            alert.showAndWait();
            return;
             }
             
             if(!(isStringDouble(partPriceCostField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Part Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Price is not a double");
            alert.showAndWait();
            return;
             }
             
             if(!(isStringInteger(partMinField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Part Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Min is not an Integer");
            alert.showAndWait();
            return;
             }
             
             if(!(isStringInteger(partMaxField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Part Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Max is not an Integer");
            alert.showAndWait();
            return;
             }
             

             
            int id = Integer.parseInt(partIDField.getText());
            String name = partNameField.getText();
            int inventory = Integer.parseInt(partInventoryField.getText());
            double price = Double.parseDouble(partPriceCostField.getText());
            int max = Integer.parseInt(partMaxField.getText());
            int min = Integer.parseInt(partMinField.getText());
            
            
            int index = (Inventory.getAllParts().indexOf(selectedPart));
            
            if(max >= min)                   
                
            {
                if(inventory <= max)
                {
                    if(inventory >= min)
                    {
                        if(partInHouseRB.isSelected())
                        {
                            int machienID = Integer.parseInt(partMachienIDField.getText());
                            InHouse inHouse = new InHouse(id, name, inventory, price, max, min, machienID);
                            Inventory.updatePart(index, inHouse);   
                        }

                        if(partOutsourcedRB.isSelected())
                        { 
                            String companyName = partMachienIDField.getText();
                            Outsourced outsourced = new Outsourced(id, name, inventory, price, max, min, companyName);
                            Inventory.updatePart(index, outsourced);
                        }

                            stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
                            scene = FXMLLoader.load(getClass().getResource("/view/MainMenu.fxml"));
                            stage.setScene(new Scene(scene));
                            stage.show();
                    }
                    
                        else 
                        {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error Dialog");
                            alert.setContentText("Inventory is less than Min!");
                            alert.showAndWait();
                        }
                }
                
                    else 
                    {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error Dialog");
                        alert.setContentText("Inventory is greater than Max!");
                        alert.showAndWait();
                    }
               
            }
                else 
                {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Dialog");
                    alert.setContentText("Max is less than the Min!");
                    alert.showAndWait();
                }
            
            
         } 
         catch(NumberFormatException e)
         {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Dialog");
            alert.setContentText("Unknown Number Format Exception, please check all dialog boxes for correct values.");
            alert.showAndWait();
         }
 
    }
    /**
     * onAction Cancel button throws up an alert box before going to the main screen, i wanted to do this because if you leave data in 
     * the fields without saving it as a new part your data will be lost.
     * @param event
     * @throws IOException 
     */
    @FXML
    private void onActionAddPartCancelBtn(ActionEvent event) throws IOException {
        
         Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to go back? All data not saved will be lost.");
        
        Optional<ButtonType> result = alert.showAndWait();
        
        if(result.isPresent() && result.get() == ButtonType.OK)
        {
        stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/view/MainMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.show();
        }
 
    }
    /**
     * this is my sendPart, this allows me to load up a selected part from my main menu 
     * parts table, into my Modify parts menu controller.
     * @param part 
     */
    public void sendPart(Part part)
    {
        selectedPart = part;
        partIDField.setText(String.valueOf(selectedPart.getId()));
        partNameField.setText(selectedPart.getName());
        partInventoryField.setText(String.valueOf(selectedPart.getInventory()));
        partPriceCostField.setText(String.valueOf(selectedPart.getPrice()));
        partMaxField.setText(String.valueOf(selectedPart.getMax()));
        partMinField.setText(String.valueOf(selectedPart.getMin()));
               
        


        if(selectedPart instanceof InHouse)
        {
           partInHouseRB.setSelected(true);
           textIdMachienIdCompanyName.setText("Machien ID");
           partMachienIDField.setText(String.valueOf(((InHouse) selectedPart).getMachienID()));
           
        }
        else 
        {
           partOutsourcedRB.setSelected(true);
           textIdMachienIdCompanyName.setText("Company Name");
           partMachienIDField.setText(((Outsourced) selectedPart).getCompanyName());
        }

         
    }
    
    
    
     /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    
}
