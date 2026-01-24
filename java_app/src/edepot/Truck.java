package edepot;

public class Truck extends Vehicle {
    private static final long serialVersionUID = 1L;
    
    private double max_cargo_capacity;

    public Truck(String make, String model, double weight, String reg_no, String vehicle_id, 
                 double max_cargo_capacity) {
        super(make, model, weight, reg_no, vehicle_id);
        this.max_cargo_capacity = max_cargo_capacity;
    }

    public double getMaxCargoCapacity() { return max_cargo_capacity; }
    public void setMaxCargoCapacity(double max_cargo_capacity) { this.max_cargo_capacity = max_cargo_capacity; }

    @Override
    public boolean availableToReassign() {
        return true;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Truck Max Cargo Cap: " + max_cargo_capacity);
    }
}
