
package com.ads.dental.service;

import com.ads.dental.model.Patient;
import com.ads.dental.repo.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository patientRepo;

    public PatientService(PatientRepository patientRepo) {
        this.patientRepo = patientRepo;
    }

    public Iterable<Patient> findAll() {
        return patientRepo.findAll();
    }

    public Optional<Patient> findByPatientNo(String patientNo) {
        return patientRepo.findByPatientNo(patientNo);
    }

    public Patient save(Patient patient) {
        return patientRepo.save(patient);
    }

    public void delete(Patient patient) {
        patientRepo.delete(patient);
    }
}
