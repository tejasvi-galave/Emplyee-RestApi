package com.rt.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.Repository.EmpRepo;
import com.rt.Service.EmpService;
import com.rt.dto.EmpDto;
import com.rt.entity.Employee;
import com.rt.mapper.EmpMapper;

@Service
public class EmpServiceImpl implements EmpService {

	@Autowired
	EmpRepo empRepo;

	@Autowired
	EmpMapper empMapper;

	@Override
	public boolean addEmp(EmpDto e) {
		Employee employee = empMapper.toEmployee(e);
		employee.setDelete(true);
		Employee emp = empRepo.save(employee);
		if (emp != null) {
			return true;
		}
		return false;

	}

	@Override
	public void updateEmp(EmpDto e) {
		Employee employee = empMapper.toEmployee(e);
		empRepo.save(employee);

	}

	@Override
	public List<EmpDto> getAll() {
		List<Employee> employee = empRepo.findAll();
		List<EmpDto> dto = employee.stream().map(emp -> empMapper.toDto(emp)).toList();
		return dto;
	}

	@Override
	public EmpDto getByID(int id) {
		Optional<Employee> e = empRepo.findById(id);
		if (e.isPresent()) {
			Employee emp = e.get();
			EmpDto dto = empMapper.toDto(emp);
			return dto;
		}
		return null;
	}

	@Override
	public void deleteEmp(int id) {
		empRepo.deleteById(id);
	}

	@Override
	public void deleteEmployee(int id) {
		Optional<Employee> e = empRepo.findById(id);
		if (e.isPresent()) {
			Employee emp = e.get();
			emp.setDelete(false);
			empRepo.save(emp);
		}
	}

}
