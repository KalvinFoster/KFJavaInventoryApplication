package model;

/**
 * This class defines what a Part is.
 * @author kalfo
 */



public abstract class Part {
    
    /**
     * Setting up private values specific to this Part Class
     */
    
    private int id;
    private String name;
    private int inventory;
    private double price;
    private int max;
    private int min;
    
    
    
    /**
     * Setting up my Constructor for my Product Class
     * @param id
     * @param name
     * @param inventory
     * @param price
     * @param max
     * @param min
     */
    
    public Part(int id, String name, int inventory, double price, int max, int min) 
    {
        this.id = id;
        this.name = name;
        this.inventory = inventory;
        this.price = price;
        this.max = max;
        this.min = min;
        
    }
    

    
    /**
     * Alt Ins to auto pull in getter and
     * setters for my Parts class.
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
    
 
}
