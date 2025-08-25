/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kfjavainventoryapplication;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.InHouse;
import model.Inventory;
import model.Outsourced;
import model.Product;


/**
 * This class is my main class that launches the program.
 * files should be located in NetBeansProjects\KFJavaInventoryApplication\dist\javadoc.
 * @author kalfo
 */
public class KFJavaInventoryApplication extends Application {
/**
 * FUTURE ENHANCEMENT: a future enhancement to the program could be when add in asssociated parts to selected product
 * you could have an absolute minimum cost, and then a marked up price. the cost would be the summed total of all the parts plus labor 
 * to construct the product. Then the marked up price can be a user defined price but that it must be sold at a higher cost than 
 * the summed total of the associated parts.
 */
    
    /**
     * implementing the override in my class file
     * this one is the bottle neck to the whole program starting
     */

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/MainMenu.fxml"));  
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Kalvin Foster - Software One Final");
        stage.show();
        
    }
    
    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {


        
        launch(args);
    }

    
    
}
