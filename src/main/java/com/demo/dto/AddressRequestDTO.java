package com.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request payload for creating or updating an {@link com.demo.model.Address}.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.address.request.description}")
public class AddressRequestDTO {

	@Schema(description = "${swagger.dto.address.street}", example = "CG Road")
	@NotEmpty(message = "{address.street.required}")
	private String street;

	@Schema(description = "${swagger.dto.address.city}", example = "Ahmedabad")
	@NotEmpty(message = "{address.city.required}")
	private String city;

	@Schema(description = "${swagger.dto.address.state}", example = "Gujarat")
	@NotEmpty(message = "{address.state.required}")
	private String state;

	/** Must be a 6-digit Indian pincode not starting with 0. */
	@Schema(description = "${swagger.dto.address.pincode}", example = "380009")
	@NotEmpty(message = "{address.pincode.required}")
	@Pattern(regexp = "^[1-9][0-9]{5}$", message = "{address.pincode.invalid}")
	private String pincode;

	@Schema(description = "${swagger.dto.address.country}", example = "India")
	@NotEmpty(message = "{address.country.required}")
	private String country;
}