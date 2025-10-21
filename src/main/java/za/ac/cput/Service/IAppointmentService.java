package za.ac.cput.Service;

import za.ac.cput.Domain.appointment.Appointment;

import java.util.List;

public interface IAppointmentService extends IService <Appointment, Long > {
    List<Appointment> findByUserId(Long userId);
    List<Appointment> getAll();
}
