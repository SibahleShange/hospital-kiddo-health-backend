package za.ac.cput.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.Domain.appointment.Appointment;
import za.ac.cput.Domain.appointment.AppointmentStatus;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.Doctor;
import za.ac.cput.Repository.ChildRepository;
import za.ac.cput.Repository.DoctorRepository;
import za.ac.cput.Service.impl.AppointmentService;


import java.time.LocalDate;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "http://localhost:3000")
public class AppointmentController {
    private final AppointmentService service;
    private final ChildRepository childRepository;
    private final DoctorRepository doctorRepository;

    @Autowired
    public AppointmentController(AppointmentService service, ChildRepository childRepository, DoctorRepository doctorRepository) {
        this.service = service;
        this.childRepository = childRepository;
        this.doctorRepository = doctorRepository;
    }

    @PostMapping("/create")
    public Appointment create(@RequestBody Appointment appointment) {
        System.out.println("=== CREATING APPOINTMENT ===");
        System.out.println("Received appointment: " + appointment);

        if (appointment.getChild() == null || appointment.getDoctor() == null) {
            throw new RuntimeException("Child and Doctor must be provided in the request");
        }

        // Fetch full Child from DB using the childId from the request
        Long childId = appointment.getChild().getChildId();
        Child child = childRepository.findById(childId)
                .orElseThrow(() -> new RuntimeException("Child not found with ID: " + childId));

        // Fetch full Doctor from DB using the doctorId from the request
        Long doctorId = appointment.getDoctor().getUserId();
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + doctorId));

        // Create a new appointment with the full entities
        Appointment newAppointment = new Appointment.Builder()
                .setAppointmentDate(appointment.getAppointmentDate())
                .setTimeSlot(appointment.getTimeSlot())
                .setNote(appointment.getNote())
                .setStatus(appointment.getStatus())
                .setChild(child)  // Set the full child entity
                .setDoctor(doctor) // Set the full doctor entity
                .build();

        System.out.println("Saving appointment with child: " + child.getChildId() + " and doctor: " + doctor.getUserId());
        Appointment saved = service.create(newAppointment);
        System.out.println("Saved appointment ID: " + saved.getAppointmentId());
        return saved;
    }

    @GetMapping("/read/{id}")
    public Appointment read(@PathVariable Long id) {
        return service.read(id);
    }

    @PutMapping("/update")
    public Appointment update(@RequestBody Appointment appointment) {
        return service.update(appointment);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/getAll")
    public List<Appointment> getAll() {
        return service.getAll();
    }

//    @GetMapping("/byDoctor/{doctorId}/date/{date}")
//    public List<Appointment> getByDoctorAndDate(
//            @PathVariable Long doctorId,
//            @PathVariable String date) {
//        LocalDate appointmentDate = LocalDate.parse(date); //yyyy-MM-dd
//        return service.getAppointmentsByDoctorAndDate(doctorId, appointmentDate);
//    }
@GetMapping("/child/{childId}")
public List<Appointment> getAppointmentsByChildId(@PathVariable Long childId) {
    // You MUST ensure your AppointmentService has a findByChildId method
    // that queries the database for appointments linked to the given childId.
    return service.getAppointmentsByChild(childId);
}

    // Add this method to your AppointmentController.java
    @GetMapping("/byDoctor/{doctorId}")
    public List<Appointment> getAppointmentsByDoctorId(@PathVariable Long doctorId) {
        System.out.println("=== FETCHING APPOINTMENTS FOR DOCTOR " + doctorId + " ===");
        List<Appointment> appointments = service.getAppointmentsByDoctor(doctorId);
        System.out.println("Found " + appointments.size() + " appointments for doctor " + doctorId);

        // Debug: Print each appointment details
        for (Appointment appointment : appointments) {
            System.out.println("Appointment ID: " + appointment.getAppointmentId());
            System.out.println("Date: " + appointment.getAppointmentDate());
            System.out.println("Status: " + appointment.getStatus());
            System.out.println("Child: " + (appointment.getChild() != null ? appointment.getChild().getName() : "null"));
            System.out.println("Doctor: " + (appointment.getDoctor() != null ? appointment.getDoctor().getName() : "null"));
            System.out.println("---");
        }

        return appointments;
    }

    // Fix the updateStatus endpoint in AppointmentController.java
    @PutMapping("/updateStatus/{appointmentId}")
    public Appointment updateAppointmentStatus(@PathVariable Long appointmentId, @RequestBody Map<String, String> statusUpdate) {
        String newStatusStr = statusUpdate.get("status");
        System.out.println("=== UPDATING APPOINTMENT " + appointmentId + " STATUS TO " + newStatusStr + " ===");

        Appointment appointment = service.read(appointmentId);
        if (appointment == null) {
            throw new RuntimeException("Appointment not found with ID: " + appointmentId);
        }

        // Convert String to AppointmentStatus enum
        AppointmentStatus newStatus;
        try {
            newStatus = AppointmentStatus.valueOf(newStatusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + newStatusStr);
        }

        // Update the status
        Appointment updatedAppointment = new Appointment.Builder()
                .copy(appointment)
                .setStatus(newStatus)
                .build();

        return service.update(updatedAppointment);
    }


}
