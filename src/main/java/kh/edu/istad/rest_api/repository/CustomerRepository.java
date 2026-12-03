package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
