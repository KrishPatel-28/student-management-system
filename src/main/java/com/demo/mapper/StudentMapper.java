package com.demo.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.demo.dto.StudentRequestDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.model.Student;

/**
 * Mapper component for converting between {@link Student} entities and DTOs.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Component
public class StudentMapper {

	/**
	 * Maps a {@link StudentRequestDTO} into a new {@link Student} entity.
	 *
	 * @param studentRequestDTO incoming request DTO
	 * @return populated Student entity
	 */
	public Student toEntity(StudentRequestDTO studentRequestDTO) {
		Student student = new Student();
		BeanUtils.copyProperties(studentRequestDTO, student);
		return student;
	}

	/**
	 * Maps a {@link Student} entity into a {@link StudentResponseDTO}.
	 *
	 * @param student source Student entity
	 * @return populated response DTO
	 */
	public StudentResponseDTO toDto(Student student) {
		StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
		BeanUtils.copyProperties(student, studentResponseDTO);
		studentResponseDTO.setDepartment(student.getDepartment().getName());
		if (student.getAddress() != null) {
			studentResponseDTO.setAddress(student.getAddress().toString());
		}
		return studentResponseDTO;
	}

	/**
	 * Maps a list of {@link Student} entities to a list of
	 * {@link StudentResponseDTO}s.
	 *
	 * @param students list of Student entities
	 * @return list of response DTOs
	 */
	public List<StudentResponseDTO> toDtoList(List<Student> students) {
		return students.stream().map(this::toDto).toList();
	}
}