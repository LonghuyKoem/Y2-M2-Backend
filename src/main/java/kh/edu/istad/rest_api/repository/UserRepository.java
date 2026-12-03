
package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User,UUID> {

}

