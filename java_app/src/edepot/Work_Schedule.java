package edepot;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Work_Schedule implements Serializable {
    private static final long serialVersionUID = 1L;

    private String client_name;
    private LocalDateTime start_date;
    private LocalDateTime end_date;
    private String state;
    private Vehicle[] vehicles;
    private Driver[] drivers;

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Work_Schedule(String client_name, LocalDateTime start_date, LocalDateTime end_date,
                         String state, Vehicle[] vehicles, Driver[] drivers) {
        this.client_name = client_name;
        this.start_date = start_date;
        this.end_date = end_date;
        this.state = state;
        this.vehicles = vehicles;
        this.drivers = drivers;
    }

    public String getClientName() { return client_name; }
    public void setClientName(String client_name) { this.client_name = client_name; }

    public LocalDateTime getStartDate() { return start_date; }
    public void setStartDate(LocalDateTime start_date) { this.start_date = start_date; }

    public LocalDateTime getEndDate() { return end_date; }
    public void setEndDate(LocalDateTime end_date) { this.end_date = end_date; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public Vehicle[] getVehicles() { return vehicles; }
    public void setVehicles(Vehicle[] vehicles) { this.vehicles = vehicles; }

    public Driver[] getDrivers() { return drivers; }
    public void setDrivers(Driver[] drivers) { this.drivers = drivers; }

    public void printDetails() {
        System.out.println("Client: " + client_name + " | State: " + state
                + " | From: " + start_date.format(FMT) + " To: " + end_date.format(FMT)
                + " | Vehicles: " + vehicles.length + " | Drivers: " + drivers.length);
    }

    public void notifyDrivers() {
        if (drivers == null || drivers.length == 0) {
            System.out.println("No drivers assigned to this schedule.");
            return;
        }
        for (Driver d : drivers) {
            System.out.println(">> Notification sent to Driver " + d.getDriverID()
                    + " for job: " + client_name + " [" + state + "]");
        }
    }
}
