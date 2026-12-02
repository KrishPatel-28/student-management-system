package com.demo.dto;

import java.util.UUID;

import org.hibernate.validator.constraints.Range;

import com.demo.model.Division;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request payload for partially updating an existing
 * {@link com.demo.model.Student}. Null fields are ignored during update;
 * provided fields are validated.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.student.update.description}")
public class StudentUpdateDTO {

	/** Allows null (no change) while rejecting empty or whitespace-only strings. */
	@Schema(description = "${swagger.dto.student.name}", example = "Krish Patel", nullable = true)
	@Pattern(regexp = "^(?!\\s*$).+", message = "{student.name.required}")
	private String name;

	@Schema(description = "${swagger.dto.student.standard}", example = "12", nullable = true)
	@Range(min = 1, max = 12)
	private Integer standard;

	@Schema(description = "${swagger.dto.student.division}", example = "B", nullable = true)
	private Division division;

	@Schema(description = "${swagger.dto.student.rollNo}", example = "102", nullable = true)
	@Positive
	private Long rollNo;

	/** Optional target department UUID if transferring departments. */
	@Schema(description = "${swagger.dto.student.departmentUuid}", example = "550e8400-e29b-41d4-a716-446655440000", nullable = true)
	private UUID departmentUuid;

	/**
	 * Optional nested address payload to create or update the student's address.
	 */
	@Schema(description = "${swagger.dto.student.address}", nullable = true)
	@Valid
	private AddressRequestDTO address;
}