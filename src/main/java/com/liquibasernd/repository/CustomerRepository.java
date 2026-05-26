package com.liquibasernd.repository;

import com.liquibasernd.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository responsible for customer persistence operations.
 *
 * Provides access to customer data stored in the system.
 *
 * @author Neel Joshi
 * @since 1.0
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

	boolean existsByEmail(String email);

	Optional<Customer> findByEmail(String email);

}