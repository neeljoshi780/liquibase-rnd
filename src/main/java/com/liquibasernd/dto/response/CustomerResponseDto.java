package com.liquibasernd.dto.response;

import lombok.*;

/**
 * Response DTO used to return customer information to API clients.
 *
 * Contains customer details exposed by customer management APIs.
 *
 * @author Neel Joshi
 * @since 1.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponseDto {

	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private String address;
	private Boolean active;

}