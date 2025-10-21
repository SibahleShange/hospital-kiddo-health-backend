package za.ac.cput.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.Domain.appointment.Appointment;
import za.ac.cput.Domain.user.Doctor;
import za.ac.cput.Repository.DoctorRepository;
import za.ac.cput.Service.IDoctorService;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService implements IDoctorService {
    private DoctorRepository doctorRepository;
@Autowired
    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
    @Override
    public Doctor create(Doctor doctor) {
        return this.doctorRepository.save(doctor);
    }

    @Override
    public Doctor read(Long id) {
        return this.doctorRepository.findById(id).orElse(null);
    }

    @Override
    public Doctor delete(Long id) {
        return this.doctorRepository.findById(id).orElse(null);
    }

    @Override
    public Doctor update(Doctor doctor) {
        // Get the existing doctor with all data
        Doctor existingDoctor = doctorRepository.findById(doctor.getUserId())
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + doctor.getUserId()));

        System.out.println("=== UPDATING DOCTOR ===");
        System.out.println("Existing doctor: " + existingDoctor.getName() + " " + existingDoctor.getSurname());
        System.out.println("Update data - Name: " + doctor.getName() + ", Surname: " + doctor.getSurname());

        // Use the builder to create updated doctor with preserved data
        Doctor.Builder builder = new Doctor.Builder();
        builder.copy(existingDoctor); // Start with all existing data

        // Update ONLY the fields that are provided and not null
        if (doctor.getName() != null && !doctor.getName().trim().isEmpty()) {
            builder.setName(doctor.getName());
            System.out.println("✅ Updated name to: " + doctor.getName());
        }

        if (doctor.getSurname() != null && !doctor.getSurname().trim().isEmpty()) {
            builder.setSurname(doctor.getSurname());
            System.out.println("✅ Updated surname to: " + doctor.getSurname());
        }

        // Update professional fields if provided
        if (doctor.getSpecialization() != null) {
            builder.setSpecialization(doctor.getSpecialization());
            System.out.println("✅ Updated specialization to: " + doctor.getSpecialization());
        }

        if (doctor.getLicenseNumber() != null) {
            builder.setLicenseNumber(doctor.getLicenseNumber());
            System.out.println("✅ Updated license number");
        }

        if (doctor.getHospital() != null) {
            builder.setHospital(doctor.getHospital());
            System.out.println("✅ Updated hospital to: " + doctor.getHospital());
        }

        // Update contact if provided
        if (doctor.getContact() != null) {
            builder.setContact(doctor.getContact());
            System.out.println("✅ Updated contact information");
        }

        // Update address if provided
        if (doctor.getAddress() != null) {
            builder.setAddress(doctor.getAddress());
            System.out.println("✅ Updated address information");
        }

        // 🔥 CRITICAL: Preserve password if not provided
        if (doctor.getPassword() == null || doctor.getPassword().trim().isEmpty()) {
            builder.setPassword(existingDoctor.getPassword());
            System.out.println("✅ Password preserved from existing record");
        } else {
            builder.setPassword(doctor.getPassword());
            System.out.println("✅ Using new password from update request");
        }

        // Build the updated doctor
        Doctor updatedDoctor = builder.build();

        System.out.println("Saving updated doctor...");
        Doctor savedDoctor = doctorRepository.save(updatedDoctor);

        System.out.println("=== DOCTOR UPDATE COMPLETE ===");
        return savedDoctor;
    }
    @Override
    public List<Doctor> getAll() {
        return this.doctorRepository.findAll();
    }

    @Override
    public Doctor findByEmail(String email) {
        Optional<Doctor> doctor = doctorRepository.findByContactEmail(email);
        return doctor.orElse(null);
    }

    @Override
    public Doctor updatePassword(Long userId, String newPassword) {
        Optional<Doctor> optionalDoctor = doctorRepository.findById(userId);

        if (optionalDoctor.isPresent()) {
            Doctor doctor = optionalDoctor.get();
            doctor.setPassword(newPassword);
            return doctorRepository.save(doctor);
        } else {
            throw new RuntimeException("Doctor not found with ID: " + userId);
        }
    }


    @Override
    public List<Appointment> getTodaysAppointments(Long doctorId) {
        return List.of();
    }

}
