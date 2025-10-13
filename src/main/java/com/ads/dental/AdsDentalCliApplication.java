
package com.ads.dental;

import com.ads.dental.model.*;
import com.ads.dental.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.*;
import java.util.*;

@SpringBootApplication
public class AdsDentalCliApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdsDentalCliApplication.class, args);
    }

    @Bean
    CommandLineRunner demoData(AddressRepository addressRepo,
                               SurgeryRepository surgeryRepo,
                               PatientRepository patientRepo,
                               DentistRepository dentistRepo,
                               AppointmentRepository appointmentRepo,
                               RoleRepository roleRepo,
                               UserRepository userRepo) {
        return args -> {
            // --- Seed Roles & User ---
            Role admin = roleRepo.findByName("ADMIN").orElseGet(() -> roleRepo.save(new Role("ADMIN")));
            UserAccount u = new UserAccount("manager", "{noop}password"); // {noop} for demo
            u.getRoles().add(admin);
            userRepo.save(u);

            // --- Addresses ---
            Address a1 = addressRepo.save(new Address("10 Main St", "Fairfield", "IA", "52557"));
            Address a2 = addressRepo.save(new Address("13 North Ave", "Fairfield", "IA", "52557"));
            Address a3 = addressRepo.save(new Address("15 West Rd", "Fairfield", "IA", "52557"));

            // --- Surgeries S10, S13, S15 ---
            Surgery s10 = surgeryRepo.save(new Surgery("S10", "Surgery 10", a1));
            Surgery s13 = surgeryRepo.save(new Surgery("S13", "Surgery 13", a2));
            Surgery s15 = surgeryRepo.save(new Surgery("S15", "Surgery 15", a3));

            // --- Patients ---
            Patient p100 = patientRepo.save(new Patient("P100", "Gillian", "White", new Address("1 Oak St","Fairfield","IA","52557")));
            Patient p105 = patientRepo.save(new Patient("P105", "Jill", "Bell", new Address("2 Pine St","Fairfield","IA","52557")));
            Patient p108 = patientRepo.save(new Patient("P108", "Ian", "MacKay", new Address("3 Elm St","Fairfield","IA","52557")));
            Patient p110 = patientRepo.save(new Patient("P110", "John", "Walker", new Address("4 Maple St","Fairfield","IA","52557")));

            // --- Dentists ---
            Dentist tony = dentistRepo.save(new Dentist("Tony", "Smith"));
            Dentist helen = dentistRepo.save(new Dentist("Helen", "Pearson"));
            Dentist robin = dentistRepo.save(new Dentist("Robin", "Plevin"));

            // --- Appointments (from table screenshot) ---
            appointmentRepo.save(new Appointment(LocalDate.of(2013,9,12), LocalTime.of(10,0), p100, tony, s15));
            appointmentRepo.save(new Appointment(LocalDate.of(2013,9,12), LocalTime.of(12,0), p105, tony, s15));
            appointmentRepo.save(new Appointment(LocalDate.of(2013,9,13), LocalTime.of(10,0), p108, helen, s10));
            appointmentRepo.save(new Appointment(LocalDate.of(2013,9,14), LocalTime.of(14,0), p108, helen, s10));
            appointmentRepo.save(new Appointment(LocalDate.of(2013,9,14), LocalTime.of(16,30), p105, robin, s15));
            appointmentRepo.save(new Appointment(LocalDate.of(2013,9,15), LocalTime.of(18,0), p110, robin, s13));

            System.out.println("=== All Appointments ===");
            appointmentRepo.findAll().forEach(a -> {
                System.out.printf("#%d %s %s with %s %s at %s %s%n",
                        a.getId(),
                        a.getDate(), a.getTime(),
                        a.getDentist().getFirstName(), a.getDentist().getLastName(),
                        a.getSurgery().getCode(), a.getSurgery().getName());
            });

            System.out.println("\n=== Find by Dentist last name: Smith ===");
            appointmentRepo.findByDentistLastName("Smith").forEach(a -> {
                System.out.printf("%s %s with %s%n", a.getDate(), a.getTime(), a.getPatient().getLastName());
            });

            System.out.println("\n=== Update one appointment time (first Helen Pearson appt -> 11:00) ===");
            appointmentRepo.findByDentistLastName("Pearson").stream().findFirst().ifPresent(ap -> {
                ap.setTime(LocalTime.of(11,0));
                appointmentRepo.save(ap);
                System.out.printf("Updated appt #%d to %s%n", ap.getId(), ap.getTime());
            });

            System.out.println("\n=== Delete a patient (P110) and cascade check (appointments will remain but FK prevents delete if referenced) ===");
            patientRepo.findByPatientNo("P110").ifPresent(p -> {
                try {
                    patientRepo.delete(p);
                } catch (Exception ex) {
                    System.out.println("Cannot delete patient P110 due to existing appointments (expected)."); 
                }
            });

            System.out.println("\nDone."); 
        };
    }
}
