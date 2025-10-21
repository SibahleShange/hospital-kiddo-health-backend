package za.ac.cput.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.Domain.user.Parent;
import za.ac.cput.Repository.ParentRepository;
import za.ac.cput.Service.IParentService;

import java.util.List;
import java.util.Optional;

@Service
public class ParentService implements IParentService {

    private ParentRepository parentRepository;

    @Autowired
    public ParentService(ParentRepository parentRepository) {
        this.parentRepository = parentRepository;
    }


    @Override
    public Parent create(Parent parent) {
        return this.parentRepository.save(parent);
    }

    @Override
    public Parent read(Long id) {
        return this.parentRepository.findById(id).orElse(null);
    }

    @Override
    public Parent delete(Long id) {
        return this.parentRepository.findById(id).orElse(null);
    }

    @Override
    public Parent update(Parent parent) {
        // Get the existing parent with all data
        Parent existingParent = parentRepository.findById(parent.getUserId())
                .orElseThrow(() -> new RuntimeException("Parent not found with ID: " + parent.getUserId()));

        System.out.println("=== UPDATING PARENT ===");
        System.out.println("Existing parent: " + existingParent.getName() + " " + existingParent.getSurname());
        System.out.println("Update data - Name: " + parent.getName() + ", Surname: " + parent.getSurname());

        // Use the builder to create updated parent with preserved data
        Parent.Builder builder = new Parent.Builder();
        builder.copy(existingParent); // Start with all existing data

        // Update ONLY the fields that are provided and not null
        if (parent.getName() != null && !parent.getName().trim().isEmpty()) {
            builder.setName(parent.getName());
            System.out.println("✅ Updated name to: " + parent.getName());
        }

        if (parent.getSurname() != null && !parent.getSurname().trim().isEmpty()) {
            builder.setSurname(parent.getSurname());
            System.out.println("✅ Updated surname to: " + parent.getSurname());
        }

        // Update contact if provided
        if (parent.getContact() != null) {
            builder.setContact(parent.getContact());
            System.out.println("✅ Updated contact information");
        }

        // Update address if provided
        if (parent.getAddress() != null) {
            builder.setAddress(parent.getAddress());
            System.out.println("✅ Updated address information");
        }

        // 🔥 CRITICAL: Preserve password if not provided
        if (parent.getPassword() == null || parent.getPassword().trim().isEmpty()) {
            builder.setPassword(existingParent.getPassword());
            System.out.println("✅ Password preserved from existing record");
        } else {
            builder.setPassword(parent.getPassword());
            System.out.println("✅ Using new password from update request");
        }

        // Build the updated parent
        Parent updatedParent = builder.build();

        System.out.println("Saving updated parent...");
        Parent savedParent = parentRepository.save(updatedParent);

        System.out.println("=== PARENT UPDATE COMPLETE ===");
        return savedParent;
    }
    @Override
    public List<Parent> getAll() {
        return this.parentRepository.findAll();
    }

    @Override
    public Parent findByEmail(String email) {
        Optional<Parent> parent = parentRepository.findByContactEmail(email);
        return parent.orElse(null);
    }

    @Override
    public Parent updatePassword(Long userId, String newPassword) {
        Optional<Parent> optionalParent = parentRepository.findById(userId);

        if (optionalParent.isPresent()) {
            Parent parent = optionalParent.get();
            parent.setPassword(newPassword);
            return parentRepository.save(parent);
        } else {
            throw new RuntimeException("Parent not found with ID: " + userId);
        }
    }
}
