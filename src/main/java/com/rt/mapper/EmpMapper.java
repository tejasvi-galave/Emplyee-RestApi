package com.rt.mapper;

import org.springframework.stereotype.Component;

import com.rt.dto.EmpDto;
import com.rt.entity.Employee;

@Component
public class EmpMapper {

	public Employee toEmployee(EmpDto e) {
		return new Employee(e.getId(), e.getEmail(), e.getDate(), e.isDelete());
	}

	public EmpDto toDto(Employee e) {
		EmpDto dto = new EmpDto();
		dto.setId(e.getId());
		dto.setEmail(e.getEmail());
		dto.setDate(e.getDate());
		return dto;
	}

}
