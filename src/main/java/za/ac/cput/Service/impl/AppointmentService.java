package za.ac.cput.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.Domain.appointment.Appointment;
import za.ac.cput.Repository.AppointmentRepository;
import za.ac.cput.Service.IAppointmentService;

import java.util.List;

@Service
public class AppointmentService implements IAppointmentService {
    
    private AppointmentRepository appointmentRepository;
@Autowired
    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }


    @Override
    public Appointment create(Appointment appointment) {
        System.out.println("Saving appointment in service: " + appointment);
        return this.appointmentRepository.save(appointment);
    }

    @Override
    public Appointment read(Long id) {
        return this.appointmentRepository.findById(id).orElse(null);
    }

    @Override
    public Appointment delete(Long id) {
        return this.appointmentRepository.findById(id).orElse(null);
    }

    @Override
    public Appointment update(Appointment appointment) {
        return this.appointmentRepository.save(appointment);
    }


    @Override
    public List<Appointment> findByUserId(Long userId) {
        return List.of();
    }

    // Add these methods to your AppointmentService
    public List<Appointment> getAppointmentsByDoctorAndDate(Long doctorId) {
        return appointmentRepository.findByDoctorUserId(doctorId);
    }

    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorUserId(doctorId);
    }

    public List<Appointment> getAppointmentsByChild(Long childId) {
        return appointmentRepository.findByChildChildId(childId);
    }

    @Override
    public List<Appointment> getAll() {
        return this.appointmentRepository.findAll();
    }
}
