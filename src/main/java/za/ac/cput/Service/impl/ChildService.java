package za.ac.cput.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Repository.ChildRepository;
import za.ac.cput.Service.IChildService;

import java.util.List;

@Service
public class ChildService implements IChildService {
    private ChildRepository childRepository;
@Autowired
    public ChildService(ChildRepository childRepository) {
        this.childRepository = childRepository;
    }

    @Override
    public Child create(Child child) {
        return this.childRepository.save(child);
    }

    @Override
    public Child read(Long id) {
        return this.childRepository.findById(id).orElse(null);
    }

    @Override
    public Child delete(Long id) {
        return this.childRepository.findById(id).orElse(null);

    }

    @Override
    public Child update(Child child) {
        // Get the existing child with all its data
        Child existingChild = childRepository.findById(child.getChildId())
                .orElseThrow(() -> new RuntimeException("Child not found"));

        System.out.println("=== UPDATING CHILD ===");
        System.out.println("Existing child: " + existingChild.getName() + " " + existingChild.getSurname());
        System.out.println("Update data: " + child.getName() + " " + child.getSurname());

        // Use the builder to create an updated child with preserved data
        Child.Builder builder = new Child.Builder();
        builder.copy(existingChild); // Start with all existing data

        // Update ONLY the fields that are provided and not null
        if (child.getName() != null && !child.getName().trim().isEmpty()) {
            builder.setName(child.getName());
            System.out.println("✅ Updated name to: " + child.getName());
        }

        if (child.getSurname() != null && !child.getSurname().trim().isEmpty()) {
            builder.setSurname(child.getSurname());
            System.out.println("✅ Updated surname to: " + child.getSurname());
        }

        // Build the updated child with preserved data and new name/surname
        Child updatedChild = builder.build();

        System.out.println("Saving updated child...");
        Child savedChild = childRepository.save(updatedChild);

        System.out.println("=== CHILD UPDATE COMPLETE ===");
        return savedChild;
    }

    @Override
    public List<Child> getAll() {
        return this.childRepository.findAll();
    }

    @Override
    public List<Child> getChildrenByParent(long parentId) {
        return childRepository.findByParentUserId(parentId);

    }

}
