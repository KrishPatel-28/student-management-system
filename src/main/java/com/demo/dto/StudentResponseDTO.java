package com.demo.dto;

import java.util.UUID;

import com.demo.model.Division;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response payload representing a student's public details.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Getter
@Setter
@NoArgsConstructor
@Schema(description = "${swagger.dto.student.response.description}")
public class StudentResponseDTO {
	@Schema(description = "${swagger.dto.student.uuid}", example = "9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d")
	private UUID uuid;

	@Schema(description = "${swagger.dto.student.name}", example = "Krish Patel")
	private String name;

	@Schema(description = "${swagger.dto.student.standard}", example = "12")
	private Integer standard;

	@Schema(description = "${swagger.dto.student.division}", example = "A")
	private Division division;

	@Schema(description = "${swagger.dto.student.rollNo}", example = "101")
	private Long rollNo;

	@Schema(description = "${swagger.dto.student.departmentName}", example = "Computer Engineering")
	private String department;

	@Schema(description = "${swagger.dto.student.formattedAddress}", example = "CG Road, Ahmedabad, Gujarat-380009, India", nullable = true)
	private String address;
}