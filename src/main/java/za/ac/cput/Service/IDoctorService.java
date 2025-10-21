package za.ac.cput.Service;

import za.ac.cput.Domain.appointment.Appointment;
import za.ac.cput.Domain.user.Doctor;

import java.util.List;

public interface IDoctorService extends IService<Doctor, Long>{
    List<Doctor> getAll();
    Doctor findByEmail(String email);
    Doctor updatePassword(Long userId, String newPassword);
    List<Appointment> getTodaysAppointments(Long doctorId);
}
