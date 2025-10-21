package za.ac.cput.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.Domain.appointment.Appointment;
import za.ac.cput.Domain.user.User;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository <Appointment, Long> {
    List<Appointment> findByChildChildId(Long childId);
    List<Appointment> findByDoctorUserId(Long doctorId);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByAppointmentDate(LocalDate date);
    List<Appointment> findByDoctorUserIdAndAppointmentDateBetweenAndStatus(Long doctorId, LocalDate startDate, LocalDate endDate, String status);


}
