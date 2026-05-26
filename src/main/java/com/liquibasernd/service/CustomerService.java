package com.liquibasernd.service;

import com.liquibasernd.dto.request.CustomerRequestDto;
import com.liquibasernd.dto.response.CustomerResponseDto;

import java.util.List;

/**
 * Defines customer management operations.
 *
 * Provides business functionality for creating, retrieving,
 * updating, and deleting customer records.
 *
 * @author Neel Joshi
 * @since 1.0
 */
public interface CustomerService {

	CustomerResponseDto createCustomer(CustomerRequestDto requestDto);

	CustomerResponseDto getCustomerById(Long id);

	List<CustomerResponseDto> getAllCustomers();

	CustomerResponseDto updateCustomer(Long id, CustomerRequestDto requestDto);

	void deleteCustomer(Long id);

}