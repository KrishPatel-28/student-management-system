package com.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request payload for creating or updating a {@link com.demo.model.Department}.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.department.request.description}")
public class DepartmentRequestDTO {

	@Schema(description = "${swagger.dto.department.name}", example = "Computer Engineering")
	@NotEmpty(message = "{department.name.required}")
	private String name;
}