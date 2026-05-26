package com.liquibasernd.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * Request DTO used to create or update customer information.
 *
 * Contains customer details received from API clients and
 * validated before processing.
 *
 * @author Neel Joshi
 * @since 1.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequestDto {

	@NotBlank(message = "First name is required")
	@Size(max = 100, message = "First name cannot exceed 100 characters")
	private String firstName;

	@NotBlank(message = "Last name is required")
	@Size(max = 100, message = "Last name cannot exceed 100 characters")
	private String lastName;

	@NotBlank(message = "Email is required")
	@Email(message = "Email must be a valid address")
	@Size(max = 150, message = "Email cannot exceed 150 characters")
	private String email;

	@Size(max = 15, message = "Phone number cannot exceed 15 characters")
	private String phoneNumber;

	@Size(max = 250, message = "Address cannot exceed 250 characters")
	private String address;

	@NotNull(message = "Active status is required")
	private Boolean active;

}