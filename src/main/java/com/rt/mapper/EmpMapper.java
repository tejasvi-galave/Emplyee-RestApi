package com.rt.mapper;

import org.springframework.stereotype.Component;

import com.rt.dto.EmpReqDto;
import com.rt.dto.EmpResDto;
import com.rt.entity.Employee;

@Component
public class EmpMapper {

	public Employee toEmployee(EmpReqDto e) {
		Employee employee = new Employee();
		employee.setId(e.getId());
		employee.setEmail(e.getEmail());
		employee.setDate(e.getDate());
		employee.setSalary(e.getSalary());

		return employee;
	}

	public EmpResDto toDto(Employee e) {
		EmpResDto dto = new EmpResDto();
		dto.setId(e.getId());
		dto.setEmail(e.getEmail());
		dto.setDate(e.getDate());
		dto.setSalary(e.getSalary());
		return dto;
	}

}
