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
import static model.Inventory.getAllParts;
import model.Outsourced;
import model.Part;
import model.Product;

/**
 * FXML Controller class that handles all of my controlls for my main menu, 
 * displays information about parts and products and allows user access into add/modify part/product menus.
 *
 * @author kalfo
 */
public class MainMenuController implements Initializable {
    
    Stage stage;
    Parent scene;

    @FXML
    private AnchorPane pane;
    
    
     @FXML
    private TableView<Part> partTableField;
    @FXML
    private TextField partSearchField;
    @FXML
    private TableColumn<Part, Integer> partIdCol;
    @FXML
    private TableColumn<Part, String> partNameCol;
    @FXML
    private TableColumn<Part, Integer> partInventoryLevelCol;
    @FXML
    private TableColumn<Part, Double> partPriceCostperUnitCol;
    
    @FXML
    private TableView<Product> productTableField;
    @FXML
    private TextField productSearchField;
    @FXML
    private TableColumn<Product, Integer> productIdCol;
    @FXML
    private TableColumn<Product, String> productNameCol;
    @FXML
    private TableColumn<Product, Integer> productInventoryLevelCol;
    @FXML
    private TableColumn<Product, Double> productPricePerUnitCol;

   
    /**
     * Listing all of my onActions for my Main Menu Controller
     * 
     */
    /**
     * searching for a part in my parts table, allowing for an ID search and name search with partial search
     * @param event 
     */
    
     @FXML
    void onActionPartSearch(ActionEvent event) {
        
        
        String q = partSearchField.getText(); // this transfers the text field into a String Variable called q
        
        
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
     * searching for a Product in my Products table, allowing for an ID search and name search with partial search
     * @param event 
     */
    @FXML
    void onActionProductSearch(ActionEvent event) {
        
         String q = productSearchField.getText(); // this transfers the text field into a String Variable called q
        
        
         try{
         Product product = Inventory.lookupProduct(Integer.parseInt(q));
         //Part product = Inventory.lookupId(Integer.parseInt(q)); // creats a veriable called part that stores
         
         if(product != null) {
         productTableField.getSelectionModel().select(product);
         //productSearchField.getSelectionModel().select(product);
         }
         else {
         throw new NumberFormatException();
         }
         }
         catch (NumberFormatException e) {
         ObservableList<Product> searchedProducts = Inventory.lookupProduct(q); //creates an array list called searched parts adds the looked up part to it
         if(searchedProducts.size() > 0) {
         productTableField.setItems(searchedProducts);
         }
         }
    }

/**
 * Add Part button takes you to the Add Parts Menu
 * @param event
 * @throws IOException 
 */
    @FXML
    private void onActionAddPartBtn(ActionEvent event) throws IOException {
        stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/view/AddPartMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.show();
    }
/**
 * ModifyPart Button has you select a part and then takes you to the Modify Parts Menu, 
 * i also create a controller that takes the selected parts information and sends it to my sendPart 
 * located in my Modify parts menu controller.
 * @param event
 * @throws IOException 
 */
    @FXML
    private void onActionModifyPartBtn(ActionEvent event) throws IOException {
        try{
                Part selectedPart = partTableField.getSelectionModel().getSelectedItem();
                FXMLLoader loader = new FXMLLoader();
                loader.setLocation(getClass().getResource("/view/ModifyPartMenu.fxml"));
                loader.load();

                // this loader just allows us to get the controller associated with this         
                ModifyPartMenuController MPMController = loader.getController();
                MPMController.sendPart(selectedPart);

                stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
                Parent scene = loader.getRoot();
                stage.setScene(new Scene(scene));
                stage.show();
                //stage.showAndWait();
        }
        catch(NullPointerException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Dialog");
                alert.setContentText("Please select an item from the Parts List");
                alert.showAndWait();
        }
      
    }
/**
 * delete part allows you to select a part from the parts table and delete it
 * @param event 
 */
    @FXML
    private void onActionDeletePartBtn(ActionEvent event) {
        
      
            
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this Part?");
        
            Optional<ButtonType> result = alert.showAndWait();

            if(result.isPresent() && result.get() == ButtonType.OK)
            {
                Inventory.deletePart(partTableField.getSelectionModel().getSelectedItem()); 
            }
    
      
   
        
    }
/**
 * AddProduct Button takes you to the AddProduct Menu
 * @param event
 * @throws IOException 
 */
    @FXML
    private void onActionAddProductBtn(ActionEvent event) throws IOException {
        stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/view/AddProductMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.show();
    }
/**
 * Modify Product button takes a selected product from the products table and sendsProduct 
 * in a controller that loads up in the modify product controller.
 * @param event
 * @throws IOException 
 */
    @FXML
    private void onActionModifyProductBtn(ActionEvent event) throws IOException {
         
        Product selectedProduct = productTableField.getSelectionModel().getSelectedItem();
        
        
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/view/ModifyProductMenu.fxml"));
        loader.load();
        
        // this loader just allows us to get the controller associated with this         
        ModifyProductMenuController MPMController = loader.getController();
        MPMController.sendProduct(selectedProduct);

        stage = (Stage) ((Button)event.getSource()).getScene().getWindow();
        Parent scene = loader.getRoot();
        stage.setScene(new Scene(scene));
        stage.show();
       
    }
/**
 * delete Product Button allows me to delete a selected product but not if that seleced product has any 
 * associated parts with it.
 * @param event 
 */
    @FXML
    private void onActionDeleteProductBtn(ActionEvent event) {
        Product selectedProduct = productTableField.getSelectionModel().getSelectedItem();
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this Part?");
        alert.setTitle("Delete Product");
        Optional<ButtonType> result = alert.showAndWait();
        
        if(!(selectedProduct.getAllAssociatedParts().isEmpty())){
            Alert alert2 = new Alert(Alert.AlertType.ERROR);
            alert2.setTitle("Warning!!!");
            alert2.setContentText("Product has associated Parts");
            alert2.showAndWait();
            return; 
        }
        
        if(result.isPresent() && result.get() == ButtonType.OK)
        {
            Inventory.deleteProduct(productTableField.getSelectionModel().getSelectedItem()); 
        }
        
    }
/**
 * Exit Program ends the program
 * @param event
 * @throws IOException 
 */
    @FXML
    private void onActionExitProgramBtn(ActionEvent event) throws IOException {
        
       System.exit(0); 
    }
    
     /**
     * Initializes the controller class.
     */
    
    /**
     * setting my table views in my Main Menu
 
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        /**
         * setting up test Data for my table views
         */
        partTableField.setItems(Inventory.getAllParts());
        partIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        partNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        partInventoryLevelCol.setCellValueFactory(new PropertyValueFactory<>("inventory"));
        partPriceCostperUnitCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        
       
        productTableField.setItems(Inventory.getAllProducts());       
        productIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        productNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        productInventoryLevelCol.setCellValueFactory(new PropertyValueFactory<>("inventory"));
        productPricePerUnitCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        
        

     
    }    
    
   
}
