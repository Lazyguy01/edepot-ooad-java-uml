package edepot;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Depot_Manager implements Serializable {
    private static final long serialVersionUID = 1L;

    private String manager_id;
    private Depot assigned_depot;

    public Depot_Manager(String manager_id, Depot assigned_depot) {
        this.manager_id = manager_id;
        this.assigned_depot = assigned_depot;
    }

    public String getManager_id() { return manager_id; }
    public void setManager_id(String manager_id) { this.manager_id = manager_id; }

    public Depot getAssigned_depot() { return assigned_depot; }
    public void setAssigned_depot(Depot assigned_depot) { this.assigned_depot = assigned_depot; }

    public void assignWorkSchedule(String clientName, LocalDateTime start, LocalDateTime end,
                                   Vehicle[] assignedVehicles, Driver[] assignedDrivers) {
        Work_Schedule ws = new Work_Schedule(clientName, start, end, "pending",
                                             assignedVehicles, assignedDrivers);
        assigned_depot.addWorkSchedule(ws);
        System.out.println("Manager " + manager_id + " created schedule for client: " + clientName);
    }

    public void reassignVehicle(Vehicle v, Depot newDepot) {
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        if (!v.availableToReassign()) {
            System.out.println("Vehicle " + v.getVehicle_id() + " is not available for reassignment.");
            return;
        }
        if (assigned_depot != null) {
            assigned_depot.removeVehicle(v);
            newDepot.addVehicle(v);
            System.out.println("Vehicle " + v.getVehicle_id() + " reassigned to depot " + newDepot.getDepot_id());
        }
    }
}
