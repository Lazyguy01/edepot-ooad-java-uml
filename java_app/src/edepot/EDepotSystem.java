package edepot;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class EDepotSystem {
    private static final String DATA_FILE = "edepot_data.ser";
    private static final DateTimeFormatter DT_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private Depot mainDepot;
    private Authenticate authSystem;

    public EDepotSystem() {
        mainDepot = loadData();
        if (mainDepot == null) {
            System.out.println("No saved data located. Initialising fresh depot...");
            mainDepot = new Depot("DEPOT-001");
            Depot_Manager dm = new Depot_Manager("MGR-001", mainDepot);
            mainDepot.setDepot_manager(dm);
        }

        User systemAdmin = new User("admin", "password123", "U-001");
        authSystem = new Authenticate(systemAdmin);
    }

    // ---- persistence ----

    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(mainDepot);
            System.out.println("Data persisted to " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Save failed: " + e.getMessage());
        }
    }

    private Depot loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (Depot) in.readObject();
        } catch (Exception e) {
            System.err.println("Could not read saved state, starting fresh. (" + e.getMessage() + ")");
            return null;
        }
    }

    // ---- entry point ----

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("============================================");
        System.out.println("       Welcome to the eDepot System");
        System.out.println("============================================");
        System.out.print("Username: ");
        String u = sc.nextLine().trim();
        System.out.print("Password: ");
        String p = sc.nextLine().trim();

        if (!authSystem.authenticateUser(u, p)) {
            System.out.println("Login failed. Exiting.");
            sc.close();
            return;
        }
        System.out.println("Login successful. Hello, " + u + "!\n");
        mainMenu(sc);
        sc.close();
    }

    // ---- main menu ----

    private void mainMenu(Scanner sc) {
        boolean on = true;
        while (on) {
            System.out.println("\n========== eDepot Main Menu ==========");
            System.out.println(" 1. View Depot Details");
            System.out.println(" 2. Add Truck");
            System.out.println(" 3. Add Tanker");
            System.out.println(" 4. Add Driver");
            System.out.println(" 5. Remove Vehicle");
            System.out.println(" 6. Remove Driver");
            System.out.println(" 7. Create Work Schedule");
            System.out.println(" 8. View Work Schedules");
            System.out.println(" 9. Notify Drivers on a Schedule");
            System.out.println("10. Reassign Vehicle to Another Depot");
            System.out.println(" 0. Save & Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":  viewDepot();             break;
                case "2":  addTruck(sc);            break;
                case "3":  addTanker(sc);           break;
                case "4":  addDriver(sc);           break;
                case "5":  removeVehicle(sc);       break;
                case "6":  removeDriver(sc);        break;
                case "7":  createSchedule(sc);      break;
                case "8":  viewSchedules();         break;
                case "9":  notifyScheduleDrivers(sc); break;
                case "10": reassignVehicle(sc);     break;
                case "0":
                    saveData();
                    System.out.println("Goodbye.");
                    on = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    // ---- menu handlers ----

    private void viewDepot() {
        mainDepot.printDetails();
    }

    private void addTruck(Scanner sc) {
        try {
            System.out.print("Make: ");           String mk = sc.nextLine().trim();
            System.out.print("Model: ");          String md = sc.nextLine().trim();
            System.out.print("Weight (kg): ");    double wt = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Reg No: ");         String rg = sc.nextLine().trim();
            System.out.print("Vehicle ID: ");     String id = sc.nextLine().trim();
            System.out.print("Max Cargo Cap: ");  double cc = Double.parseDouble(sc.nextLine().trim());
            mainDepot.addVehicle(new Truck(mk, md, wt, rg, id, cc));
            System.out.println("Truck registered.");
        } catch (NumberFormatException e) {
            System.out.println("Error: please enter a valid number for weight/capacity.");
        }
    }

    private void addTanker(Scanner sc) {
        try {
            System.out.print("Make: ");               String mk = sc.nextLine().trim();
            System.out.print("Model: ");               String md = sc.nextLine().trim();
            System.out.print("Weight (kg): ");         double wt = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Reg No: ");              String rg = sc.nextLine().trim();
            System.out.print("Vehicle ID: ");          String id = sc.nextLine().trim();
            System.out.print("Max Liquid Cap: ");      double lc = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Liquid Type (e.g. oil): "); String tp = sc.nextLine().trim();
            mainDepot.addVehicle(new Tanker(mk, md, wt, rg, id, lc, tp));
            System.out.println("Tanker registered.");
        } catch (NumberFormatException e) {
            System.out.println("Error: please enter a valid number for weight/capacity.");
        }
    }

    private void addDriver(Scanner sc) {
        System.out.print("Driver ID: ");
        String did = sc.nextLine().trim();
        if (did.isEmpty()) {
            System.out.println("Driver ID cannot be empty.");
            return;
        }
        mainDepot.addDriver(new Driver(did));
        System.out.println("Driver registered.");
    }

    private void removeVehicle(Scanner sc) {
        Vehicle[] vList = mainDepot.getVehicles();
        if (vList.length == 0) { System.out.println("No vehicles to remove."); return; }
        System.out.println("Current vehicles:");
        for (int i = 0; i < vList.length; i++) {
            System.out.print("  [" + i + "] ");
            vList[i].printDetails();
        }
        System.out.print("Enter index to remove: ");
        try {
            int idx = Integer.parseInt(sc.nextLine().trim());
            if (idx < 0 || idx >= vList.length) { System.out.println("Index out of range."); return; }
            mainDepot.removeVehicle(vList[idx]);
            System.out.println("Vehicle removed.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid index.");
        }
    }

    private void removeDriver(Scanner sc) {
        Driver[] dList = mainDepot.getDrivers();
        if (dList.length == 0) { System.out.println("No drivers to remove."); return; }
        System.out.println("Current drivers:");
        for (int i = 0; i < dList.length; i++) {
            System.out.println("  [" + i + "] " + dList[i].getDriverID());
        }
        System.out.print("Enter index to remove: ");
        try {
            int idx = Integer.parseInt(sc.nextLine().trim());
            if (idx < 0 || idx >= dList.length) { System.out.println("Index out of range."); return; }
            mainDepot.removeDriver(dList[idx]);
            System.out.println("Driver removed.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid index.");
        }
    }

    private void createSchedule(Scanner sc) {
        Depot_Manager mgr = mainDepot.getDepot_manager();
        if (mgr == null) { System.out.println("No manager assigned to this depot."); return; }

        try {
            System.out.print("Client name: ");
            String client = sc.nextLine().trim();
            System.out.print("Start date-time (dd-MM-yyyy HH:mm): ");
            LocalDateTime start = LocalDateTime.parse(sc.nextLine().trim(), DT_FMT);
            System.out.print("End date-time   (dd-MM-yyyy HH:mm): ");
            LocalDateTime end = LocalDateTime.parse(sc.nextLine().trim(), DT_FMT);

            // pick vehicles
            Vehicle[] allV = mainDepot.getVehicles();
            System.out.println("Assign vehicles (enter IDs comma-separated, or leave blank):");
            for (Vehicle v : allV) {
                System.out.println("  " + v.getVehicle_id() + " - " + v.getMake() + " " + v.getModel());
            }
            System.out.print("> ");
            String vInput = sc.nextLine().trim();
            Vehicle[] schedVehicles = pickVehicles(vInput);

            // pick drivers
            Driver[] allD = mainDepot.getDrivers();
            System.out.println("Assign drivers (enter IDs comma-separated, or leave blank):");
            for (Driver d : allD) {
                System.out.println("  " + d.getDriverID());
            }
            System.out.print("> ");
            String dInput = sc.nextLine().trim();
            Driver[] schedDrivers = pickDrivers(dInput);

            mgr.assignWorkSchedule(client, start, end, schedVehicles, schedDrivers);
        } catch (DateTimeParseException e) {
            System.out.println("Error: date must follow dd-MM-yyyy HH:mm format.");
        }
    }

    private Vehicle[] pickVehicles(String csv) {
        if (csv.isEmpty()) return new Vehicle[0];
        String[] ids = csv.split(",");
        java.util.ArrayList<Vehicle> picked = new java.util.ArrayList<>();
        for (String raw : ids) {
            Vehicle v = mainDepot.findVehicleById(raw.trim());
            if (v != null) picked.add(v);
        }
        return picked.toArray(new Vehicle[0]);
    }

    private Driver[] pickDrivers(String csv) {
        if (csv.isEmpty()) return new Driver[0];
        String[] ids = csv.split(",");
        java.util.ArrayList<Driver> picked = new java.util.ArrayList<>();
        for (String raw : ids) {
            Driver d = mainDepot.findDriverById(raw.trim());
            if (d != null) picked.add(d);
        }
        return picked.toArray(new Driver[0]);
    }

    private void viewSchedules() {
        List<Work_Schedule> schedules = mainDepot.getWorkSchedules();
        if (schedules.isEmpty()) {
            System.out.println("No work schedules exist yet.");
            return;
        }
        System.out.println("--- All Work Schedules ---");
        for (int i = 0; i < schedules.size(); i++) {
            System.out.print("[" + i + "] ");
            schedules.get(i).printDetails();
        }
    }

    private void notifyScheduleDrivers(Scanner sc) {
        List<Work_Schedule> schedules = mainDepot.getWorkSchedules();
        if (schedules.isEmpty()) { System.out.println("No schedules to notify on."); return; }
        viewSchedules();
        System.out.print("Enter schedule index to notify: ");
        try {
            int idx = Integer.parseInt(sc.nextLine().trim());
            if (idx < 0 || idx >= schedules.size()) { System.out.println("Out of range."); return; }
            schedules.get(idx).notifyDrivers();
        } catch (NumberFormatException e) {
            System.out.println("Invalid index.");
        }
    }

    private void reassignVehicle(Scanner sc) {
        Depot_Manager mgr = mainDepot.getDepot_manager();
        if (mgr == null) { System.out.println("No manager on this depot."); return; }

        Vehicle[] vList = mainDepot.getVehicles();
        if (vList.length == 0) { System.out.println("No vehicles available."); return; }
        System.out.println("Pick vehicle to reassign:");
        for (int i = 0; i < vList.length; i++) {
            System.out.print("  [" + i + "] ");
            vList[i].printDetails();
        }
        try {
            System.out.print("Vehicle index: ");
            int vi = Integer.parseInt(sc.nextLine().trim());
            if (vi < 0 || vi >= vList.length) { System.out.println("Out of range."); return; }

            System.out.print("Target depot ID (will create if new): ");
            String targetId = sc.nextLine().trim();
            Depot target = new Depot(targetId);
            mgr.reassignVehicle(vList[vi], target);
        } catch (NumberFormatException e) {
            System.out.println("Invalid index.");
        }
    }

    // ---- main ----

    public static void main(String[] args) {
        new EDepotSystem().start();
    }
}
