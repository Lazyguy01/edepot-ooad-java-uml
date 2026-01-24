package edepot;

import java.io.Serializable;

public class Authenticate implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private User user;

    public Authenticate(User user) {
        this.user = user;
    }

    public boolean authenticateUser(String usernameInput, String passwordInput) {
        if (this.user == null) {
            return false;
        }
        return this.user.getUsername().equals(usernameInput) && 
               this.user.getPassword().equals(passwordInput);
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
