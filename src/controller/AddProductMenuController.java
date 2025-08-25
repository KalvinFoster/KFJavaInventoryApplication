/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import model.InHouse;
import model.Inventory;
import model.Outsourced;
import model.Part;
import model.Product;

/**
 * FXML Controller class called AddProduct that adds a product to my Inventory class and allows for associated parts
 * with each product.
 *
 * @author kalfo
 */
public class AddProductMenuController implements Initializable {
    
    Stage stage;
    Parent scene;
    private ObservableList<Part> associatedParts = FXCollections.observableArrayList();
         
    @FXML
    private AnchorPane pane;
    
    
    @FXML
    private TextField productIdField;
    @FXML
    private TextField productNameField;
    @FXML
    private TextField productInventoryField;
    @FXML
    private TextField productPriceField;
    @FXML
    private TextField productMaxField;
    @FXML
    private TextField productMinField;
    @FXML
    private TextField productSearchField;
    
    
    
    @FXML
    private TableView<Part> partTableField;
    @FXML
    private TableColumn<Part, Integer> partIdCol;
    @FXML
    private TableColumn<Part, String> partNameCol;
    @FXML
    private TableColumn<Part, Integer> partInventoryCol;
    @FXML
    private TableColumn<Part, Double> partPriceCol;
    
    
    @FXML
    private TableColumn<Part, Integer> associatedPartIdCol;
    @FXML
    private TableColumn<Part, String> associatedPartNameCol;
    @FXML
    private TableColumn<Part, Integer> associatedPartInventoryLevelCol;
    @FXML
    private TableColumn<Part, Double> associatedPartPriceCol;
    @FXML
    private TableView<Part> associatedPartTableField;


    /**
     * Search Product, searches for products with matching IDs and for matching or partial matching names.
     * @param event 
     */
    
    @FXML
    private void onActionSearchProduct(ActionEvent event) {
        
         
        String q = productSearchField.getText(); // this transfers the text field into a String Variable called q
        
        
        try{
            Part part = Inventory.lookupId(Integer.parseInt(q)); // creats a veriable called part that stores 
            
            if(part != null) {
                 partTableField.getSelectionModel().select(part);
            }
            else {
                throw new NumberFormatException();
            }
        } 
        catch (NumberFormatException e) {
            ObservableList<Part> searchedParts = Inventory.lookupPart(q); //creates an array list called searched parts adds the looked up part to it
            if(searchedParts.size() > 0) {
                partTableField.setItems(searchedParts);
            }
        }
        
    }

    /**
     * AddProductAddButton takes a selected part from the part table and adds a copy of it
     * into the associated parts table, which is store in an associated Parts arraylist.
     * @param event 
     */
    @FXML
    private void onActionAddProductAddBtn(ActionEvent event) {
        
        Part selectedPart = partTableField.getSelectionModel().getSelectedItem();
       
        if (selectedPart == null){
            return;
        }
        
        associatedParts.add(selectedPart);
        
    }

    /**
     * remove associated part goes into the specific associated parts arraylist and deletes the selected associated part form it
     * @param event 
     */
    
    @FXML
    private void onActionAddProductRemoveAssociatedPartBtn(ActionEvent event) {
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this Part?");
        
        Optional<ButtonType> result = alert.showAndWait();
        
        if(result.isPresent() && result.get() == ButtonType.OK)
        {
            Part selectedPart = partTableField.getSelectionModel().getSelectedItem();
       
            if (selectedPart == null){
                return;
            }
            associatedParts.remove(selectedPart);
        }
        
    }

/**
     * My onAction save Product button when clicked runs through the various exceptions and null pointers that 
     * can happen when inputting data in the wrong fields. i check to see when saving a part if 
     * the logic is correct and then i add the product to my Inventory along with an instance of the associated parts arraylist.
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
    private void onActionAddProductSaveBtn(ActionEvent event) throws IOException {
        
         /**
         * setting up parse for my input fields on add part
         */
        
        try
         {
             
             if(!(isStringEmpty(productNameField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Must provide a Name for your Product");
            alert.showAndWait();
            return;
             }
             
              
            if(!(isStringInteger(productInventoryField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Inventory is not an Integer");
            alert.showAndWait();
            return;
             }
             
             if(!(isStringDouble(productPriceField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Price is not a double");
            alert.showAndWait();
            return;
             }
             
             if(!(isStringInteger(productMinField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Min is not an Integer");
            alert.showAndWait();
            return;
             }
             
             if(!(isStringInteger(productMaxField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Add Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Max is not an Integer");
            alert.showAndWait();
            return;
             } 
             
            int id = Inventory.generatePartID();
            String name = productNameField.getText();
            int inventory = Integer.parseInt(productInventoryField.getText());
            double price = Double.parseDouble(productPriceField.getText());
            int max = Integer.parseInt(productMaxField.getText());
            int min = Integer.parseInt(productMinField.getText());
            
            //int index = Inventory.getAllProducts().indexOf(selectedProduct);
            //int index = (Inventory.getAllParts().indexOf(selectedPart));
            
            if(max >= min)                    
                
            {
                if(inventory <= max)
                {
                    if(inventory >= min)
                    {
                        //associatedParts
                        Product product = new Product( id, name, inventory, price, max, min);
                        
                        for(Part part : associatedParts){
                            product.addAssociatedPart(part);
                        }
                        
                       
                        
                        Inventory.addProduct(product);
                      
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
 * addProduct cancel button gives you an alert when trying to leave the addproduct menu, and takes
 * you straight back to main menu.
 * @param event
 * @throws IOException 
 */
    @FXML
    private void onActionAddProductCancelBtn(ActionEvent event) throws IOException {
        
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
     * Initializes the controller class.
     */
    
    /**
     * setting up my table views inside of AddProduct menu.
     * @param url referanced Table views.
     * @param rb referanced Table views.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        partTableField.setItems(Inventory.getAllParts());
        partIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        partNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        partInventoryCol.setCellValueFactory(new PropertyValueFactory<>("inventory"));
        partPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        
               
        associatedPartTableField.setItems(associatedParts);
        associatedPartIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        associatedPartNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        associatedPartInventoryLevelCol.setCellValueFactory(new PropertyValueFactory<>("inventory"));
        associatedPartPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        
    }    
    
    /**
     * checking to see if a string is an Integer. 
     * @param s is the selected string. 
     * @return if return is true or false. 
     */
    public static boolean isStringInteger(String s) {
    try { 
        Integer.parseInt(s); 
    } catch(NumberFormatException e) { 
        return false; 
    } catch(NullPointerException e) {
        return false;
    }
   
    return true;
}

/**
 * checking to see if a string is a Double.
 * @param s is the selected string.
 * @return if return is true or false.
 */
public static boolean isStringDouble(String s) {
    try { 
        Double.parseDouble(s); 
    } catch(NumberFormatException e) { 
        return false; 
    } catch(NullPointerException e) {
        return false;
    }
   
    return true;
}
  /**
   * checking to see if a string have white space, null pointer or if it is empty.
   * @param str is the selected String
   * @return if its true or false
   */
public static boolean isStringEmpty(String str){
    
    
    if(str != null && !str.trim().isEmpty()){
        return true;
    }
    return false;
}
    
}
