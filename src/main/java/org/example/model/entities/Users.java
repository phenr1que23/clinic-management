package org.example.model.entities;

import org.example.model.enums.Role;

public class Users {
    private Long id;
    private String name;
    private String email;
    private String password;
    private Role role;

    public Users() {}

    public Users(Long id, String name, String email, String password, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    public boolean isDoctor() {
        return this.role == Role.DOCTOR;
    }

    public boolean isPatient() {
        return this.role == Role.PATIENT;
    }
}
