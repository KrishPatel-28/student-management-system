package com.demo.dto;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response payload representing an address's public details.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.address.response.description}")
public class AddressResponseDTO {
	@Schema(description = "${swagger.dto.address.uuid}", example = "123e4567-e89b-12d3-a456-426614174000")
	private UUID uuid;

	@Schema(description = "${swagger.dto.address.street}", example = "CG Road")
	private String street;

	@Schema(description = "${swagger.dto.address.city}", example = "Ahmedabad")
	private String city;

	@Schema(description = "${swagger.dto.address.state}", example = "Gujarat")
	private String state;

	@Schema(description = "${swagger.dto.address.pincode}", example = "380009")
	private String pincode;

	@Schema(description = "${swagger.dto.address.country}", example = "India")
	private String country;
}