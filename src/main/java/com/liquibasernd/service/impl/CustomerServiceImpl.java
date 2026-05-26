package com.liquibasernd.service.impl;

import com.liquibasernd.dto.request.CustomerRequestDto;
import com.liquibasernd.dto.response.CustomerResponseDto;
import com.liquibasernd.model.Customer;
import com.liquibasernd.repository.CustomerRepository;
import com.liquibasernd.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implements customer management business operations.
 *
 * Handles validation, persistence, retrieval, update, and delete
 * operations for customer records.
 *
 * @author Neel Joshi
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;

	@Override
	public CustomerResponseDto createCustomer(CustomerRequestDto requestDto) {
		if (customerRepository.existsByEmail(requestDto.getEmail())) {
			throw new RuntimeException("Customer already exists with email: " + requestDto.getEmail());
		}

		Customer customer = Customer.builder()
				.firstName(requestDto.getFirstName())
				.lastName(requestDto.getLastName())
				.email(requestDto.getEmail())
				.phoneNumber(requestDto.getPhoneNumber())
				.address(requestDto.getAddress())
				.active(requestDto.getActive())
				.build();

		return mapToResponse(customerRepository.save(customer));
	}

	@Override
	public CustomerResponseDto getCustomerById(Long id) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

		return mapToResponse(customer);
	}

	@Override
	public List<CustomerResponseDto> getAllCustomers() {
		return customerRepository.findAll()
				.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public CustomerResponseDto updateCustomer(Long id, CustomerRequestDto requestDto) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

		customerRepository.findByEmail(requestDto.getEmail())
				.filter(existingCustomer -> !existingCustomer.getId().equals(id))
				.ifPresent(existingCustomer -> {
					throw new RuntimeException("Customer already exists with email: " + requestDto.getEmail());
				});

		customer.setFirstName(requestDto.getFirstName());
		customer.setLastName(requestDto.getLastName());
		customer.setEmail(requestDto.getEmail());
		customer.setPhoneNumber(requestDto.getPhoneNumber());
		customer.setAddress(requestDto.getAddress());
		customer.setActive(requestDto.getActive());

		return mapToResponse(customerRepository.save(customer));
	}

	@Override
	public void deleteCustomer(Long id) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

		customerRepository.delete(customer);
	}

	private CustomerResponseDto mapToResponse(Customer customer) {
		return CustomerResponseDto.builder()
				.id(customer.getId())
				.firstName(customer.getFirstName())
				.lastName(customer.getLastName())
				.email(customer.getEmail())
				.phoneNumber(customer.getPhoneNumber())
				.address(customer.getAddress())
				.active(customer.getActive())
				.build();
	}

}