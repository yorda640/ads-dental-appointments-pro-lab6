
package com.ads.dental.service;

import com.ads.dental.model.Surgery;
import com.ads.dental.repo.SurgeryRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class SurgeryService {
    private final SurgeryRepository surgeryRepo;

    public SurgeryService(SurgeryRepository surgeryRepo) {
        this.surgeryRepo = surgeryRepo;
    }

    public Iterable<Surgery> findAll() {
        return surgeryRepo.findAll();
    }

    public Optional<Surgery> findByCode(String code) {
        return surgeryRepo.findByCode(code);
    }

    public Surgery save(Surgery surgery) {
        return surgeryRepo.save(surgery);
    }
}
