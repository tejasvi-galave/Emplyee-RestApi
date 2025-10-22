package com.rt.mapper;

import org.springframework.stereotype.Component;

import com.rt.dto.AddressReqDto;
import com.rt.dto.AddressResDto;
import com.rt.entity.Address;
import com.rt.entity.Employee;

@Component
public class AddressMapper {

	public Address toEntity(AddressReqDto addressDto) {
		Address ad = new Address();
		ad.setAddressId(addressDto.getAddressId());
		ad.setCity(addressDto.getCity());
		ad.setState(addressDto.getState());
		Employee e = new Employee();
		e.setId(addressDto.getId());
		ad.setEmployee(e);
		return ad;
	}

	public AddressResDto toDto(Address ad) {
		AddressResDto dto = new AddressResDto();
		dto.setAddressId(ad.getAddressId());
		dto.setCity(ad.getCity());
		dto.setState(ad.getState());
		dto.setEmail(ad.getEmployee().getEmail());
		dto.setDate(ad.getEmployee().getDate());
		return dto;
	}
}
