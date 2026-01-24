package edepot;

public class Tanker extends Vehicle {
    private static final long serialVersionUID = 1L;
    
    private double max_liquid_capacity;
    private String type;

    public Tanker(String make, String model, double weight, String reg_no, String vehicle_id, 
                  double max_liquid_capacity, String type) {
        super(make, model, weight, reg_no, vehicle_id);
        this.max_liquid_capacity = max_liquid_capacity;
        this.type = type;
    }

    public double getMaxLiquidCapacity() { return max_liquid_capacity; }
    public void setMaxLiquidCapacity(double max_liquid_capacity) { this.max_liquid_capacity = max_liquid_capacity; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public boolean availableToReassign() {
        return true; 
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Tanker Type: " + type + ", Max Liquid Cap: " + max_liquid_capacity);
    }
}
