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
 * FXML Controller class Modify Products and saves them under the old products index, allows for associated parts with 
 * each product.
 *
 * @author kalfo
 */
public class ModifyProductMenuController implements Initializable {
    
    Stage stage;
    Parent scene;
    
    private Product selectedProduct;
    private ObservableList<Part> associatedParts = FXCollections.observableArrayList();
            //selectedProduct.getAllAssociatedParts();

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
    private TableColumn<Part, Integer> partIdCol;
    @FXML
    private TableColumn<Part, String> partNameCol;
    @FXML
    private TableColumn<Part, Integer> partInventoryCol;
    @FXML
    private TableColumn<Part, Double> partPriceCol;
    @FXML
    private TableView<Part> partTableField;
    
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
  * searching for a part inside of my parts table that is also inside of my Modify Product Menu
  * allows for ID search and Partial string Name searches along with name search.
  * @param event 
  */   
    @FXML
    void onActionSearchProduct(ActionEvent event) {
        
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
 * addProductAdd button adds a selected part from my parts table to my associated parts bin 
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
     * this button allows me to remove an associated part from my associated parts array list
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
     * can happen when inputting data in the wrong fields. i check to see when saving a Product if 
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
        
        try {
            
            if(!(isStringEmpty(productNameField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modufy Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Must provide a Name for your Product");
            alert.showAndWait();
            return;
             }
        
        if(!(isStringInteger(productInventoryField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Inventory is not an Integer");
            alert.showAndWait();
            return;
        
        }
        
        if(!(isStringInteger(productMinField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Min is not an Integer");
            alert.showAndWait();
            return;
        
        }
        
        if(!(isStringInteger(productMaxField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Max is not an Integer");
            alert.showAndWait();
            return;
        
        }
        
        if(!(isStringDouble(productPriceField.getText()))){
        
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Product Menu");
            alert.setHeaderText("Invalid");
            alert.setContentText("Price is not an Integer");
            alert.showAndWait();
            return;
        
        }
        
        Integer inventory = Integer.parseInt(productInventoryField.getText());
        Integer max = Integer.parseInt(productMaxField.getText());
        Integer min = Integer.parseInt(productMinField.getText());
        
        if(max < min) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Product Menu");
            alert.setHeaderText("Error in the Min and Max Fields");
            alert.setContentText("Max needs to be greater than Min");
            alert.showAndWait();
            return; 
        }
        
        if(inventory < min || inventory > max) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error in Modify Product Menu");
            alert.setHeaderText("Error in the inventory field");
            alert.setContentText("Inventory needs to be between Max and Min.");
            alert.showAndWait();
            return; 
        }
        
        int index = Inventory.getAllProducts().indexOf(selectedProduct);
        
        selectedProduct.setId(Integer.parseInt(productIdField.getText()));
        selectedProduct.setName(productNameField.getText());
        selectedProduct.setInventory(Integer.parseInt(productInventoryField.getText()));
        selectedProduct.setPrice(Double.parseDouble(productPriceField.getText()));
        selectedProduct.setMax(Integer.parseInt(productMaxField.getText()));
        selectedProduct.setMin(Integer.parseInt(productMinField.getText()));
        selectedProduct.getAllAssociatedParts().clear();
        
        
        
        for(Part part : associatedParts){
        selectedProduct.addAssociatedPart(part);
        }
        
        Inventory.updateProduct(index, selectedProduct);
        
        
        stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/view/MainMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.show();
        }
        
        
        catch(NumberFormatException e) {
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
     * this is my sendProduct, this allows me to load up a selected product from my main menu 
     * Product table, into my Modify product menu controller.
     */
    public void sendProduct(Product product)
    {
        selectedProduct = product;
        productIdField.setText(String.valueOf(selectedProduct.getId()));
        productNameField.setText(selectedProduct.getName());
        productInventoryField.setText(String.valueOf(selectedProduct.getInventory()));
        productPriceField.setText(String.valueOf(selectedProduct.getPrice()));
        productMaxField.setText(String.valueOf(selectedProduct.getMax()));
        productMinField.setText(String.valueOf(selectedProduct.getMin()));
        associatedParts.addAll(selectedProduct.getAllAssociatedParts());
       
        
    }
    
    /**
     * Initializes the controller class.
     */
    /**
     * setting up my table views inside of AddProduct menu
     * @param url
     * @param rb 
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
    
  
}

