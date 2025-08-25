package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * This class defines what a product is.
 * @author kalfo
 */



public class Product {
    
    
    /**
     * Associated Parts Array List
     */
    private ObservableList<Part> associatedParts = FXCollections.observableArrayList();
    /**
     * Setting variables for my Product Class
     */
    private int id;
    private String name;
    private int inventory;
    private double price;
    private int max;
    private int min;
    
 
    
public Product(int id, String name, int inventory, double price, int max, int min) 
    {
        this.id = id;
        this.name = name;
        this.inventory = inventory;
        this.price = price;
        this.max = max;
        this.min = min;
        
    }

/**
 *  Getter and Setter
 */


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getInventory() {
        return inventory;
    }

    public void setInventory(int inventory) {
        this.inventory = inventory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public int getMin() {
        return min;
    }

    public void setMin(int min) {
        this.min = min;
    }
    
    /**
     * Add Associated Part to my associatedParts arraylist
     */
    public void addAssociatedPart(Part part)
    {
        associatedParts.add(part);
    }
    
    
    
    /**
     * Delete Associated Part in my associatedParts arraylist
     */
    public boolean deleteAssociatedPart(Part selectedAssociatedPart)
    {
        for(Part part : associatedParts)
        {
            //Inventory.deletePart(associatedPartTableField.getSelectionModel().getSelectedItem());
            if(part == selectedAssociatedPart)
                return associatedParts.remove(part);
        }
        return false;
    }

    
    /**
     * Get All Associated Parts from my associatedParts arraylist
     * @return 
     */
    public ObservableList<Part> getAllAssociatedParts()
    {
        return associatedParts;
    }
    
    
    
    
    

}
