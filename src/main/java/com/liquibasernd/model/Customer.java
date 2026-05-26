package com.liquibasernd.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Represents customer information maintained by the system.
 *
 * Stores personal and contact details required for customer
 * management operations.
 *
 * @author Neel Joshi
 * @since 1.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String firstName;

	@Column(name = "middle_name", length = 100)
	private String middleName;

	@Column(nullable = false, length = 100)
	private String lastName;

	@Column(nullable = false, unique = true, length = 150)
	private String email;

	@Column(length = 15)
	private String phoneNumber;

	@Column(length = 250)
	private String address;

	@Column(nullable = false, columnDefinition = "TINYINT(1)")
	private Boolean active;

}