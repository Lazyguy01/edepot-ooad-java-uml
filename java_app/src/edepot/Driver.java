package edepot;

import java.io.Serializable;

public class Driver implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String driver_id;

    public Driver(String driver_id) {
        this.driver_id = driver_id;
    }

    public String getDriverID() {
        return driver_id;
    }

    public void setDriverID(String driver_id) {
        this.driver_id = driver_id;
    }
}
