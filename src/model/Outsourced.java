
package model;

/**
 * This class defines what an outsourced part is.
 * @author kalfo
 */
public class Outsourced extends Part {
    private String companyName;

    /**
     * set up a constructor for my inHouse class
     * @param id
     * @param name
     * @param inventory
     * @param price
     * @param max
     * @param min
     * @param companyName 
     */
    
    public Outsourced(int id, String name, int inventory, double price, int max, int min, String companyName) {
        super(id, name, inventory, price, max, min);
        this.companyName = companyName;
    }

    
    
     /**
     * Need getter and setter for MachienID
     * @return 
     */
    /**
     * Sets Company Name for Outsourced Part
     * @return 
     */
    public String getCompanyName() {
        return companyName;
    }
/**
 * returns company Name
 * @param companyName 
 */
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
  

    
    
}
