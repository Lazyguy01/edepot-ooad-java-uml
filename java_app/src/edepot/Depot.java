package edepot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Depot implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Vehicle> vehicles;
    private List<Driver> drivers;
    private List<Work_Schedule> workSchedules;
    private Depot_Manager depot_manager;
    private String depot_id;

    public Depot(String depot_id) {
        this.depot_id = depot_id;
        this.vehicles = new ArrayList<>();
        this.drivers = new ArrayList<>();
        this.workSchedules = new ArrayList<>();
    }

    public void addVehicle(Vehicle v) {
        if (v != null) vehicles.add(v);
    }

    public void addDriver(Driver d) {
        if (d != null) drivers.add(d);
    }

    public void removeVehicle(Vehicle v) {
        vehicles.remove(v);
    }

    public void removeDriver(Driver d) {
        drivers.remove(d);
    }

    public Vehicle[] getVehicles() {
        return vehicles.toArray(new Vehicle[0]);
    }

    public Driver[] getDrivers() {
        return drivers.toArray(new Driver[0]);
    }

    public Depot_Manager getDepot_manager() { return depot_manager; }
    public void setDepot_manager(Depot_Manager dm) { this.depot_manager = dm; }

    public String getDepot_id() { return depot_id; }
    public void setDepot_id(String depot_id) { this.depot_id = depot_id; }

    public void addWorkSchedule(Work_Schedule ws) {
        if (ws != null) workSchedules.add(ws);
    }

    public List<Work_Schedule> getWorkSchedules() {
        return workSchedules;
    }

    public Vehicle findVehicleById(String vid) {
        for (Vehicle v : vehicles) {
            if (v.getVehicle_id().equalsIgnoreCase(vid)) return v;
        }
        return null;
    }

    public Driver findDriverById(String did) {
        for (Driver d : drivers) {
            if (d.getDriverID().equalsIgnoreCase(did)) return d;
        }
        return null;
    }

    public void printDetails() {
        System.out.println("--- Depot Details (" + depot_id + ") ---");
        System.out.println("Manager ID: " + (depot_manager != null ? depot_manager.getManager_id() : "None"));
        System.out.println("Vehicles (" + vehicles.size() + "):");
        if (vehicles.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (int i = 0; i < vehicles.size(); i++) {
                System.out.print("  [" + i + "] ");
                vehicles.get(i).printDetails();
            }
        }
        System.out.println("Drivers (" + drivers.size() + "):");
        if (drivers.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (int i = 0; i < drivers.size(); i++) {
                System.out.println("  [" + i + "] Driver ID: " + drivers.get(i).getDriverID());
            }
        }
        System.out.println("Work Schedules (" + workSchedules.size() + "):");
        if (workSchedules.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (int i = 0; i < workSchedules.size(); i++) {
                System.out.print("  [" + i + "] ");
                workSchedules.get(i).printDetails();
            }
        }
    }
}
