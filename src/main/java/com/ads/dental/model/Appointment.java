
package com.ads.dental.model;

import jakarta.persistence.*;
import java.time.*;

@Entity
@Table(name = "appointments")
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime time;

    @ManyToOne(optional = false)
    private Patient patient;

    @ManyToOne(optional = false)
    private Dentist dentist;

    @ManyToOne(optional = false)
    private Surgery surgery;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status = AppointmentStatus.CONFIRMED;

    public Appointment() {}

    public Appointment(LocalDate date, LocalTime time, Patient patient, Dentist dentist, Surgery surgery) {
        this.date = date; this.time = time; this.patient = patient; this.dentist = dentist; this.surgery = surgery;
    }

    public Long getId() { return id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Dentist getDentist() { return dentist; }
    public void setDentist(Dentist dentist) { this.dentist = dentist; }
    public Surgery getSurgery() { return surgery; }
    public void setSurgery(Surgery surgery) { this.surgery = surgery; }
    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }
}
