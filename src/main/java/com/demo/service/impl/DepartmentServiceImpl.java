package com.demo.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.dto.DepartmentRequestDTO;
import com.demo.dto.DepartmentResponseDTO;
import com.demo.dto.StudentResponseDTO;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.locale.MessageByLocaleService;
import com.demo.mapper.DepartmentMapper;
import com.demo.mapper.StudentMapper;
import com.demo.model.Department;
import com.demo.repository.DepartmentRepository;
import com.demo.service.DepartmentService;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementation of {@link DepartmentService} handling department CRUD,
 * paginated retrieval, and student queries.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Slf4j
@Getter
@Setter
@AllArgsConstructor
@Service
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepository departmentRepository;
	private final DepartmentMapper departmentMapper;
	private final StudentMapper studentMapper;
	private final MessageByLocaleService messageByLocaleService;

	@Override
	public DepartmentResponseDTO create(DepartmentRequestDTO departmentRequestDTO) throws ConflictException {
		log.debug("Creating department with name={}", departmentRequestDTO.getName());
		// Enforce unique department names
		if (departmentRepository.existsByName(departmentRequestDTO.getName())) {
			log.warn("Department already exists with name={}", departmentRequestDTO.getName());
			throw new ConflictException(messageByLocaleService.getMessage("department.already.exists", null));
		}
		DepartmentResponseDTO created = departmentMapper
				.toDto(departmentRepository.save(departmentMapper.toEntity(departmentRequestDTO)));
		log.info("Department created with uuid={}", created.getUuid());
		return created;
	}

	@Override
	public DepartmentResponseDTO read(UUID uuid) throws NotFoundException {
		log.debug("Reading department with uuid={}", uuid);
		return departmentMapper.toDto(readEntity(uuid));
	}

	@Override
	public Department readEntity(UUID uuid) throws NotFoundException {
		return departmentRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Department not found for uuid={}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("department.not.found", new Object[] { uuid }));
		});
	}

	/**
	 * Fetches a page of departments using 1-based page indexing converted to
	 * 0-based for Spring Data.
	 */
	@Override
	public List<DepartmentResponseDTO> readAll(int pageNo, int pageSize, String sortBy, String sortDir) {
		log.debug("Fetching departments: pageNo={}, pageSize={}, sortBy={}, sortDir={}", pageNo, pageSize, sortBy,
				sortDir);
		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy);
		List<DepartmentResponseDTO> departments = departmentMapper
				.toDtoList(departmentRepository.findAll(PageRequest.of(pageNo - 1, pageSize, sort)).getContent());
		log.info("Fetched {} department(s) for pageNo={}, pageSize={}", departments.size(), pageNo, pageSize);
		return departments;
	}

	@Override
	public List<StudentResponseDTO> getStudents(UUID uuid, int pageNo, int pageSize, String sortBy, String sortDir)
			throws NotFoundException {
		log.debug("Fetching students of department uuid={}: pageNo={}, pageSize={}, sortBy={}, sortDir={}", uuid,
				pageNo, pageSize, sortBy, sortDir);
		if (!existsByUuid(uuid)) {
			log.warn("Cannot fetch students, department not found for uuid={}", uuid);
			throw new NotFoundException(
					messageByLocaleService.getMessage("department.not.found", new Object[] { uuid }));
		}
		// 1-based page number converted to 0-based for Spring Data
		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy);
		List<StudentResponseDTO> students = studentMapper.toDtoList(
				departmentRepository.findStudentsByDepartmentUuid(uuid, PageRequest.of(pageNo - 1, pageSize, sort))
						.getContent());
		log.info("Fetched {} student(s) for department uuid={}, pageNo={}, pageSize={}", students.size(), uuid,
				pageNo, pageSize);
		return students;
	}

	@Override
	@Transactional
	public DepartmentResponseDTO update(UUID uuid, DepartmentRequestDTO departmentRequestDTO)
			throws NotFoundException, ConflictException {
		log.debug("Updating department with uuid={}", uuid);
		Department department = readEntity(uuid);
		// Ensure no other department already uses the target name
		if (departmentRepository.existsByNameAndUuidNot(departmentRequestDTO.getName(), uuid)) {
			log.warn("Cannot update department uuid={}, name={} is already used", uuid,
					departmentRequestDTO.getName());
			throw new ConflictException(messageByLocaleService.getMessage("department.already.exists", null));
		}
		department.setName(departmentRequestDTO.getName());
		DepartmentResponseDTO updated = departmentMapper.toDto(departmentRepository.save(department));
		log.info("Department updated with uuid={}", uuid);
		return updated;
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return departmentRepository.existsByUuid(uuid);
	}

	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.debug("Deleting department with uuid={}", uuid);
		if (!existsByUuid(uuid)) {
			log.warn("Cannot delete, department not found for uuid={}", uuid);
			throw new NotFoundException(
					messageByLocaleService.getMessage("department.not.found", new Object[] { uuid }));
		}
		departmentRepository.deleteByUuid(uuid);
		log.info("Department deleted with uuid={}", uuid);
	}
}