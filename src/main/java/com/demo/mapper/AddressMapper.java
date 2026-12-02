package com.demo.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.demo.dto.AddressRequestDTO;
import com.demo.dto.AddressResponseDTO;
import com.demo.model.Address;

/**
 * Mapper component for converting between {@link Address} entities and DTOs.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Component
public class AddressMapper {

	/**
	 * Maps an {@link AddressRequestDTO} into a new {@link Address} entity.
	 *
	 * @param addressRequestDTO incoming request DTO
	 * @return populated Address entity
	 */
	public Address toEntity(AddressRequestDTO addressRequestDTO) {
		Address address = new Address();
		BeanUtils.copyProperties(addressRequestDTO, address);

		return address;
	}

	/**
	 * Maps an {@link Address} entity into an {@link AddressResponseDTO}.
	 *
	 * @param address source Address entity
	 * @return populated response DTO
	 */
	public AddressResponseDTO toDto(Address address) {
		AddressResponseDTO addressResponseDTO = new AddressResponseDTO();
		BeanUtils.copyProperties(address, addressResponseDTO);

		return addressResponseDTO;
	}

	/**
	 * Maps a list of {@link Address} entities to a list of
	 * {@link AddressResponseDTO}s.
	 *
	 * @param addresses list of Address entities
	 * @return list of response DTOs
	 */
	public List<AddressResponseDTO> toDtoList(List<Address> addresses) {
		return addresses.stream().map(this::toDto).toList();
	}
}