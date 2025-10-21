package za.ac.cput.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.Parent;
import za.ac.cput.Service.impl.ChildService;
import za.ac.cput.Service.impl.ParentService;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/parent")
@CrossOrigin(origins = "http://localhost:3000")
public class ParentController {

    private ParentService parentService;
    private ChildService childService;

    @Autowired
    public ParentController(ParentService parentService, ChildService childService) {
        this.parentService = parentService;
        this.childService = childService;
    }


    @PostMapping("/create")
    public Parent create(@RequestBody Parent parent) {
        return parentService.create(parent);
    }

    @GetMapping("/read/{userId}")
    public Parent read(@PathVariable Long userId){
        return parentService.read(userId);
    }

    @PutMapping("/update")
    public Parent update(@RequestBody Parent parent) {
        return parentService.update(parent);
    }

    @DeleteMapping("/delete/{userId}")
    public Parent delete(@PathVariable Long userId){
        parentService.delete(userId);
        return null;
    }

    @GetMapping("/getAll")
    public List<Parent> getAll(){
        return parentService.getAll();
    }

    @PostMapping("/login")
    public Parent login(@RequestBody Map<String, String> loginRequest) {

        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        String role = loginRequest.get("role");

        System.out.println("=== LOGIN ATTEMPT ===");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Role: " + role);

        if (email == null || password == null || role == null) {
            System.out.println("ERROR: Missing email, password, or role");
            throw new RuntimeException("Missing email, password, or role");
        }

        email = email.trim();
        password = password.trim();
        role = role.trim();

        System.out.println("Searching for parent with email: " + email);
        Parent parent = parentService.findByEmail(email);

        if (parent == null) {
            System.out.println("ERROR: No parent found with email: " + email);

            // Let's check what parents exist in the database
            List<Parent> allParents = parentService.getAll();
            System.out.println("All parents in database:");
            for (Parent p : allParents) {
                System.out.println("Parent: " + p.getName() + " " + p.getSurname() +
                        ", Email: " + (p.getContact() != null ? p.getContact().getEmail() : "NULL"));
            }

            throw new RuntimeException("Invalid credentials");
        }

        System.out.println("Parent found: " + parent.getName() + " " + parent.getSurname());
        System.out.println("Stored password: " + parent.getPassword());
        System.out.println("Stored role: " + parent.getRole());

        if (!parent.getPassword().trim().equals(password) ||
                !parent.getRole().name().equalsIgnoreCase(role)) {
            System.out.println("ERROR: Password or role mismatch");
            System.out.println("Password match: " + parent.getPassword().trim().equals(password));
            System.out.println("Role match: " + parent.getRole().name().equalsIgnoreCase(role));
            throw new RuntimeException("Invalid credentials");
        }

        List<Child> children = childService.getChildrenByParent(parent.getUserId());
        System.out.println("Found " + children.size() + " children");

        Parent parentWithChildren = new Parent.Builder()
                .copy(parent)
                .setChildren(children)
                .build();

        parentWithChildren.setPassword(null);
        System.out.println("=== LOGIN SUCCESSFUL ===");
        return parentWithChildren;
    }

    // Get parent by email
// Get parent by email - FIXED VERSION
    @GetMapping("/byEmail/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email) {
        try {
            System.out.println("=== GET BY EMAIL REQUEST ===");
            System.out.println("Searching for parent with email: " + email);

            Parent parent = parentService.findByEmail(email.trim());

            if (parent == null) {
                System.out.println("Parent not found for email: " + email);

                // Debug: Show all parents in database
                List<Parent> allParents = parentService.getAll();
                System.out.println("All parents in database:");
                for (Parent p : allParents) {
                    String parentEmail = (p.getContact() != null ? p.getContact().getEmail() : "NULL");
                    System.out.println("Parent: " + p.getName() + " " + p.getSurname() +
                            ", Email: " + parentEmail + ", ID: " + p.getUserId());
                }

                return ResponseEntity.status(404).body("Parent not found with email: " + email);
            }

            parent.setPassword(null); // don't send password back
            System.out.println("Parent found: " + parent.getName() + " " + parent.getSurname());
            System.out.println("Parent ID: " + parent.getUserId());
            return ResponseEntity.ok(parent);

        } catch (Exception e) {
            System.out.println("Error in getByEmail: " + e.getMessage());
            return ResponseEntity.status(500).body("Server error: " + e.getMessage());
        }
    }

    // Update parent password
    @PutMapping("/updatePassword/{userId}")
    public Parent updatePassword(@PathVariable Long userId, @RequestBody Map<String, String> request) {
        String newPassword = request.get("password");
        return parentService.updatePassword(userId, newPassword);
    }
}
