
package model;

/**
 *this class defines parts that are InHouse.
 * @author kalfo
 */
public class InHouse extends Part {
    private int machienID;

    /**
     * set up a constructor for my inHouse class and adding Machine Id top the list
     * must make super to extend from Part class
     * @param id
     * @param name
     * @param inventory
     * @param price
     * @param max
     * @param min
     * @param machienID 
     */
    
    public InHouse(int id, String name, int inventory, double price, int max, int min, int machienID) {
        super(id, name, inventory, price, max, min);
        this.machienID = machienID;
    }

    
     /**
     * Need getter and setter for MachienID
     * @return 
     */
    /**
     * Sets machienId for InHouse Part
     * @param machienID 
     */
    public void setMachienID(int machienID) {
        this.machienID = machienID;
    }
    
/**
 * returns inhouse machien ID
 * @return 
 */
    public int getMachienID() {
        return machienID;
    }

    
  


    
    
}
