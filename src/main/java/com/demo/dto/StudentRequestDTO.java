package com.demo.dto;

import java.util.UUID;

import org.hibernate.validator.constraints.Range;

import com.demo.model.Division;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request payload for creating a new {@link com.demo.model.Student}.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.student.request.description}")
public class StudentRequestDTO {

	@Schema(description = "${swagger.dto.student.name}", example = "Krish Patel")
	@NotEmpty(message = "{student.name.required}")
	private String name;

	@Schema(description = "${swagger.dto.student.standard}", example = "12")
	@NotNull(message = "{student.standard.required}")
	@Range(min = 1, max = 12, message = "{student.standard.range}")
	private Integer standard;

	@Schema(description = "${swagger.dto.student.division}", example = "A")
	@NotNull(message = "{student.division.required}")
	private Division division;

	@Schema(description = "${swagger.dto.student.rollNo}", example = "101")
	@NotNull(message = "{student.rollNo.required}")
	@Positive
	private Long rollNo;

	/** Public UUID of the department to assign the student to. */
	@Schema(description = "${swagger.dto.student.departmentUuid}", example = "550e8400-e29b-41d4-a716-446655440000")
	@NotNull(message = "{student.department.required}")
	private UUID departmentUuid;

	/** Optional nested address payload; validated only when non-null. */
	@Schema(description = "${swagger.dto.student.address}", nullable = true)
	@Valid
	private AddressRequestDTO address;
}