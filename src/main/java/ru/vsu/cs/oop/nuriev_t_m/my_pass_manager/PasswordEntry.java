package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.UUID;

public class PasswordEntry {
    private String id;
    private String serviceName;
    private String username;
    private String password;

    public PasswordEntry(String serviceName, String username, String password) {
        this.id = UUID.randomUUID().toString();
        this.serviceName = serviceName;
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
