package com.demo.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.dto.StudentRequestDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.dto.StudentUpdateDTO;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.locale.MessageByLocaleService;
import com.demo.mapper.AddressMapper;
import com.demo.mapper.StudentMapper;
import com.demo.model.Division;
import com.demo.model.Student;
import com.demo.repository.StudentRepository;
import com.demo.service.AddressService;
import com.demo.service.DepartmentService;
import com.demo.service.StudentService;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementation of {@link StudentService} handling student persistence,
 * validation, and partial updates.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Slf4j
@Getter
@Setter
@AllArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	private final DepartmentService departmentService;
	private final AddressService addressService;
	private final StudentMapper studentMapper;
	private final AddressMapper addressMapper;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Validates roll number uniqueness, attaches department and optional address,
	 * and saves the student.
	 */
	@Override
	public StudentResponseDTO create(StudentRequestDTO studentRequestDTO) throws NotFoundException, ConflictException {
		log.debug("Creating student: standard={}, division={}, rollNo={}", studentRequestDTO.getStandard(),
				studentRequestDTO.getDivision(), studentRequestDTO.getRollNo());
		if (studentRepository.existsByStandardAndDivisionAndRollNo(studentRequestDTO.getStandard(),
				studentRequestDTO.getDivision(), studentRequestDTO.getRollNo())) {
			log.warn("Student already exists: standard={}, division={}, rollNo={}", studentRequestDTO.getStandard(),
					studentRequestDTO.getDivision(), studentRequestDTO.getRollNo());
			throw new ConflictException(messageByLocaleService.getMessage("student.already.exists", null));
		}

		Student student = studentMapper.toEntity(studentRequestDTO);
		student.setDepartment(departmentService.readEntity(studentRequestDTO.getDepartmentUuid()));
		// Persist nested address automatically via CascadeType.ALL when provided
		if (studentRequestDTO.getAddress() != null) {
			student.setAddress(addressMapper.toEntity(studentRequestDTO.getAddress()));
		}

		StudentResponseDTO created = studentMapper.toDto(studentRepository.save(student));
		log.info("Student created with uuid={}", created.getUuid());
		return created;
	}

	@Override
	public StudentResponseDTO read(UUID uuid) throws NotFoundException {
		log.debug("Reading student with uuid={}", uuid);
		return studentMapper.toDto(readEntity(uuid));
	}

	/**
	 * Fetches a page of students using 1-based page indexing converted to 0-based
	 * for Spring Data.
	 */
	@Override
	public List<StudentResponseDTO> readAll(int pageNo, int pageSize, String sortBy, String sortDir) {
		log.debug("Fetching students: pageNo={}, pageSize={}, sortBy={}, sortDir={}", pageNo, pageSize, sortBy,
				sortDir);
		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy);
		List<StudentResponseDTO> students = studentMapper
				.toDtoList(studentRepository.findAll(PageRequest.of(pageNo - 1, pageSize, sort)).getContent());
		log.info("Fetched {} student(s) for pageNo={}, pageSize={}", students.size(), pageNo, pageSize);
		return students;
	}

	/**
	 * Partially updates non-null fields of an existing student after verifying roll
	 * number uniqueness.
	 */
	@Override
	@Transactional
	public StudentResponseDTO update(UUID uuid, StudentUpdateDTO studentUpdateDTO)
			throws NotFoundException, ConflictException {
		log.debug("Updating student with uuid={}", uuid);
		Student student = readEntity(uuid);

		// Compute effective values before querying to prevent false self-conflicts
		Integer standardChecker = studentUpdateDTO.getStandard() != null ? studentUpdateDTO.getStandard()
				: student.getStandard();
		Division divisionChecker = studentUpdateDTO.getDivision() != null ? studentUpdateDTO.getDivision()
				: student.getDivision();
		Long rollNoChecker = studentUpdateDTO.getRollNo() != null ? studentUpdateDTO.getRollNo() : student.getRollNo();

		if (studentRepository.existsByStandardAndDivisionAndRollNoAndUuidNot(standardChecker, divisionChecker,
				rollNoChecker, uuid)) {
			log.warn("Cannot update student uuid={}, standard={}, division={}, rollNo={} is already taken", uuid,
					standardChecker, divisionChecker, rollNoChecker);
			throw new ConflictException(messageByLocaleService.getMessage("student.already.exists", null));
		}

		if (studentUpdateDTO.getName() != null) {
			student.setName(studentUpdateDTO.getName());
		}
		if (studentUpdateDTO.getStandard() != null) {
			student.setStandard(studentUpdateDTO.getStandard());
		}
		if (studentUpdateDTO.getDivision() != null) {
			student.setDivision(studentUpdateDTO.getDivision());
		}
		if (studentUpdateDTO.getRollNo() != null) {
			student.setRollNo(studentUpdateDTO.getRollNo());
		}
		if (studentUpdateDTO.getDepartmentUuid() != null) {
			student.setDepartment(departmentService.readEntity(studentUpdateDTO.getDepartmentUuid()));
		}
		// Attach new address if absent, otherwise update existing managed address in
		// place
		if (studentUpdateDTO.getAddress() != null) {
			if (student.getAddress() == null) {
				student.setAddress(addressMapper.toEntity(studentUpdateDTO.getAddress()));
			} else {
				BeanUtils.copyProperties(studentUpdateDTO.getAddress(), student.getAddress());
			}
		}

		StudentResponseDTO updated = studentMapper.toDto(studentRepository.save(student));
		log.info("Student updated with uuid={}", uuid);
		return updated;
	}

	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.debug("Deleting student with uuid={}", uuid);
		if (!existsByUuid(uuid)) {
			log.warn("Cannot delete, student not found for uuid={}", uuid);
			throw new NotFoundException(messageByLocaleService.getMessage("student.not.found", new Object[] { uuid }));
		}
		studentRepository.deleteByUuid(uuid);
		log.info("Student deleted with uuid={}", uuid);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return studentRepository.existsByUuid(uuid);
	}

	@Override
	public Student readEntity(UUID uuid) throws NotFoundException {
		return studentRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Student not found for uuid={}", uuid);
			return new NotFoundException(messageByLocaleService.getMessage("student.not.found", new Object[] { uuid }));
		});
	}
}