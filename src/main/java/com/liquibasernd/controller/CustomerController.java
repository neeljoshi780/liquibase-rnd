package com.liquibasernd.controller;

import com.liquibasernd.dto.request.CustomerRequestDto;
import com.liquibasernd.dto.response.CustomerResponseDto;
import com.liquibasernd.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for customer management APIs.
 *
 * Provides endpoints to create, retrieve, update, and delete
 * customer records.
 *
 * @author Neel Joshi
 * @since 1.0
 */
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

	private final CustomerService customerService;

	@PostMapping
	public ResponseEntity<CustomerResponseDto> createCustomer(
			@Valid @RequestBody CustomerRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(customerService.createCustomer(requestDto));
	}

	@GetMapping("/{id}")
	public ResponseEntity<CustomerResponseDto> getCustomerById(@PathVariable Long id) {
		return ResponseEntity.ok(customerService.getCustomerById(id));
	}

	@GetMapping
	public ResponseEntity<List<CustomerResponseDto>> getAllCustomers() {
		return ResponseEntity.ok(customerService.getAllCustomers());
	}

	@PutMapping("/{id}")
	public ResponseEntity<CustomerResponseDto> updateCustomer(
			@PathVariable Long id,
			@Valid @RequestBody CustomerRequestDto requestDto) {

		return ResponseEntity.ok(customerService.updateCustomer(id, requestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
		customerService.deleteCustomer(id);
		return ResponseEntity.noContent().build();
	}

}