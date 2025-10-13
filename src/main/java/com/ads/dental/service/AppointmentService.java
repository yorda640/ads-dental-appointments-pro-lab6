
package com.ads.dental.service;

import com.ads.dental.model.Appointment;
import com.ads.dental.repo.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepo;

    public AppointmentService(AppointmentRepository appointmentRepo) {
        this.appointmentRepo = appointmentRepo;
    }

    public Appointment save(Appointment appointment) {
        return appointmentRepo.save(appointment);
    }

    public Iterable<Appointment> findAll() {
        return appointmentRepo.findAll();
    }

    public Optional<Appointment> findById(Long id) {
        return appointmentRepo.findById(id);
    }

    public List<Appointment> findByDentistLastName(String lastName) {
        return appointmentRepo.findByDentistLastName(lastName);
    }

    public List<Appointment> findByDate(LocalDate date) {
        return appointmentRepo.findByDate(date);
    }

    public void delete(Long id) {
        appointmentRepo.deleteById(id);
    }
}
