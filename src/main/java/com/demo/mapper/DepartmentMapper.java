package com.demo.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.demo.dto.DepartmentRequestDTO;
import com.demo.dto.DepartmentResponseDTO;
import com.demo.model.Department;

/**
 * Mapper component for converting between {@link Department} entities and DTOs.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Component
public class DepartmentMapper {

	/**
	 * Maps a {@link DepartmentRequestDTO} into a new {@link Department} entity.
	 *
	 * @param departmentRequestDTO incoming request DTO
	 * @return populated Department entity
	 */
	public Department toEntity(DepartmentRequestDTO departmentRequestDTO) {
		Department department = new Department();
		BeanUtils.copyProperties(departmentRequestDTO, department);
		return department;
	}

	/**
	 * Maps a {@link Department} entity into a {@link DepartmentResponseDTO}.
	 *
	 * @param department source Department entity
	 * @return populated response DTO
	 */
	public DepartmentResponseDTO toDto(Department department) {
		DepartmentResponseDTO departmentResponseDTO = new DepartmentResponseDTO();
		BeanUtils.copyProperties(department, departmentResponseDTO);
		return departmentResponseDTO;
	}

	/**
	 * Maps a list of {@link Department} entities to a list of
	 * {@link DepartmentResponseDTO}s.
	 *
	 * @param departments list of Department entities
	 * @return list of response DTOs
	 */
	public List<DepartmentResponseDTO> toDtoList(List<Department> departments) {
		return departments.stream().map(this::toDto).toList();
	}
}