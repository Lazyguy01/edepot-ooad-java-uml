package edepot;

import java.io.Serializable;

public abstract class Vehicle implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String make;
    private String model;
    private double weight;
    private String reg_no;
    private String vehicle_id;

    public Vehicle(String make, String model, double weight, String reg_no, String vehicle_id) {
        this.make = make;
        this.model = model;
        this.weight = weight;
        this.reg_no = reg_no;
        this.vehicle_id = vehicle_id;
    }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getReg_no() { return reg_no; }
    public void setReg_no(String reg_no) { this.reg_no = reg_no; }

    public String getVehicle_id() { return vehicle_id; }
    public void setVehicle_id(String vehicle_id) { this.vehicle_id = vehicle_id; }

    public void printDetails() {
        System.out.println("Vehicle ID: " + vehicle_id + ", Reg: " + reg_no + 
                           ", Make: " + make + ", Model: " + model + ", Weight: " + weight);
    }

    public abstract boolean availableToReassign();
}
