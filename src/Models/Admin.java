package Models;

import Utils.Constants;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Admin {
    private long adminID ;
    private String adminName ;
    private String passwordHash ;
    private String Role ;


    public String getAdminName() {
        return adminName;
    }
    public long getAdminID() {
        return adminID;
    }
    public String getRole() {
        return Role;
    }
    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }
    public void setRole(String role) {
        Role = role;
    }


}
