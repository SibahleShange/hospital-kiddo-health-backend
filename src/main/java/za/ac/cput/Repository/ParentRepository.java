package za.ac.cput.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.Domain.user.Parent;
import za.ac.cput.Domain.user.User;

import java.util.Optional;

@Repository
public interface ParentRepository  extends JpaRepository<Parent, Long> {
    Optional<Parent> findByContactEmail(String email);
}
