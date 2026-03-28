package org.example.model.entities;

import java.util.List;
import java.util.Date;

public class Patients {
    private Users user;
    private Date dateOfBirth;
    private String phone;
    private List<Appointments> appointments;

    public Patients() {
    }

    public Patients(String phone, Date dateOfBirth, Users user) {
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.user = user;
    }

    public Users getUser() {
        return user;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public String getPhone() {
        return phone;
    }

}
