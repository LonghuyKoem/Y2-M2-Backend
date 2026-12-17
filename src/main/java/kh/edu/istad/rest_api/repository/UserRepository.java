package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

<<<<<<< Updated upstream
import java.util.UUID;

public interface UserRepository extends JpaRepository<User,UUID> {

=======
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername (String username);
    Optional<User> findByUsernameAndIsActive (String username, Boolean isActive);
    List<User> findByIsActive (Boolean isActive);
    Boolean existsByUsername (String username);
    @Query(
    value = """
    SELECT EXISTS(
    SELECT u.id, u.username
    FROM User AS u
    WHERE u.username = ?1
    )""", nativeQuery = false)
    Boolean checkByUsername(String username);
>>>>>>> Stashed changes
}
