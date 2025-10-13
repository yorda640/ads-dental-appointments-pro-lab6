
package com.ads.dental.service;

import com.ads.dental.model.Dentist;
import com.ads.dental.repo.DentistRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DentistService {
    private final DentistRepository dentistRepo;

    public DentistService(DentistRepository dentistRepo) {
        this.dentistRepo = dentistRepo;
    }

    public Iterable<Dentist> findAll() {
        return dentistRepo.findAll();
    }

    public List<Dentist> findByLastName(String lastName) {
        return dentistRepo.findByLastName(lastName);
    }

    public Dentist save(Dentist dentist) {
        return dentistRepo.save(dentist);
    }
}
