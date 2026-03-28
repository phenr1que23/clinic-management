package org.example.model.entities;

import org.example.model.enums.AppointmentStatus;

import java.util.Date;

public class Appointments {
    private Long id;
    private AppointmentStatus appointmentStatus;
    private Doctors doctor;
    private Patients patients;
    private Date dateTime;

    public Appointments(Long id, AppointmentStatus appointmentStatus, Doctors doctor, Patients patients, Date dateTime) {
        this.id = id;
        this.appointmentStatus = appointmentStatus;
        this.doctor = doctor;
        this.patients = patients;
        this.dateTime = dateTime;
    }

    public Long getId() {
        return id;
    }

    public AppointmentStatus getAppointmentStatus() {
        return appointmentStatus;
    }

    public Doctors getDoctor() {
        return doctor;
    }

    public Patients getPatients() {
        return patients;
    }

    public Date getDateTime() {
        return dateTime;
    }

    public void finalizeAppointment(){
        this.appointmentStatus = AppointmentStatus.FINISHED;
    }
    public void cancelAppointment(){
        this.appointmentStatus = AppointmentStatus.CANCELLED;
    }
    public void scheduleAppointment(){
        this.appointmentStatus = AppointmentStatus.SCHEDULED;
    }
}
