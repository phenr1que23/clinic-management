package org.example.model.entities;

import java.util.List;

public class Doctors {
    private Users user;
    private String crm;
    private String speciality;
    private List<Appointments> appointments;


    public Doctors() {}

    public Doctors(Users user, String crm, String speciality) {
        this.user = user;
        this.crm = crm;
        this.speciality = speciality;
    }

    public Users getUser() {
        return user;
    }

    public String getCrm() {
        return crm;
    }

    public String getSpeciality() {
        return speciality;
    }
}
