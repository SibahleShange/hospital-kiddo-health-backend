package za.ac.cput.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.Doctor;
import za.ac.cput.Service.impl.ChildService;
import za.ac.cput.Service.impl.DoctorService;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/doctor")
@CrossOrigin(origins = "http://localhost:3000")
public class DoctorController {
    private DoctorService doctorService;
    private ChildService childService; // Add ChildService

    @Autowired
    public DoctorController(DoctorService doctorService, ChildService childService) {
        this.doctorService = doctorService;
        this.childService = childService; // Initialize ChildService
    }
 @PostMapping("/create")
// public ResponseEntity<Doctor> create(@RequestBody Doctor doctor) {
//     Doctor savedDoctor = doctorService.create(doctor);
//     return ResponseEntity.ok(savedDoctor);
// }
 public Doctor create(@RequestBody Doctor doctor) {
        return doctorService.create(doctor);
 }

// @GetMapping("/read/{userId}")
//    public Doctor read(@PathVariable Long userId){
//        return doctorService.read(userId);
// }
@GetMapping("/read/{userId}")
public ResponseEntity<Doctor> read(@PathVariable Long userId) {
    Doctor doctor = doctorService.read(userId);
    if (doctor == null) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(doctor);
}

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody Doctor doctor) {
        try {
            System.out.println("=== UPDATE DOCTOR REQUEST ===");
            System.out.println("Doctor ID: " + doctor.getUserId());
            System.out.println("Name: " + doctor.getName());
            System.out.println("Surname: " + doctor.getSurname());
            System.out.println("Specialization: " + doctor.getSpecialization());

            if (doctor.getContact() != null) {
                System.out.println("Contact Email: " + doctor.getContact().getEmail());
                System.out.println("Contact Phone: " + doctor.getContact().getCellphone());
            }

            if (doctor.getAddress() != null) {
                System.out.println("Address Street: " + doctor.getAddress().getStreet());
                System.out.println("Address City: " + doctor.getAddress().getCity());
            }

            Doctor updatedDoctor = doctorService.update(doctor);
            System.out.println("=== UPDATE SUCCESSFUL ===");
            return ResponseEntity.ok(updatedDoctor);

        } catch (Exception e) {
            System.out.println("=== UPDATE FAILED: " + e.getMessage() + " ===");
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error updating doctor: " + e.getMessage());
        }
    }

  @GetMapping("/getAll")
    public List<Doctor> getAll(){
        return doctorService.getAll();
  }

    @PostMapping("/login")
    public Doctor login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        String role = loginRequest.get("role");

        Doctor doctor = doctorService.findByEmail(email);
        if (doctor == null) {
            System.out.println("Doctor not found for email: " + email);
            throw new RuntimeException("Invalid credentials");
        }

        if (!doctor.getPassword().equals(password) ||
                !doctor.getRole().toString().equalsIgnoreCase(role)) {
            throw new RuntimeException("Invalid credentials");
        }

        doctor.setPassword(null);
        System.out.println("Doctor login successful for email: " + email);
        return doctor;
    }

    // Get doctor by email logic for forgot password
    @GetMapping("/byEmail/{email}")
    public Doctor getByEmail(@PathVariable String email) {
        Doctor doctor = doctorService.findByEmail(email.trim());
        if (doctor == null) {
            throw new RuntimeException("Doctor not found");
        }
        doctor.setPassword(null);
        return doctor;
    }

    // Update doctor password
    @PutMapping("/updatePassword/{userId}")
    public Doctor updatePassword(@PathVariable Long userId, @RequestBody Map<String, String> request) {
        String newPassword = request.get("password");
        return doctorService.updatePassword(userId, newPassword);
    }
    // ADD THIS NEW ENDPOINT: Get all children for doctor dashboard
    @GetMapping("/children/all")
    public ResponseEntity<List<Child>> getAllChildren() {
        List<Child> children = childService.getAll();
        if (children == null || children.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(children);
    }

    // Optional: Get children with specific criteria
    @GetMapping("/children/requiring-review")
    public ResponseEntity<List<Child>> getChildrenRequiringReview() {
        // You can implement specific logic here for children needing review
        List<Child> allChildren = childService.getAll();
        // Filter logic would go here based on your business rules
        return ResponseEntity.ok(allChildren);
    }


}


