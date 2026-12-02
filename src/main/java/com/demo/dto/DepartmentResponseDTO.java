package com.demo.dto;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response payload representing a department's public details.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.department.response.description}")
public class DepartmentResponseDTO {
	@Schema(description = "${swagger.dto.department.uuid}", example = "550e8400-e29b-41d4-a716-446655440000")
	private UUID uuid;

	@Schema(description = "${swagger.dto.department.name}", example = "Computer Engineering")
	private String name;
}