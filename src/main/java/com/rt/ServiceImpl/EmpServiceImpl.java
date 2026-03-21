package com.rt.ServiceImpl;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.Repository.EmpRepo;
import com.rt.Service.EmpService;
import com.rt.dto.EmpReqDto;
import com.rt.dto.EmpResDto;
import com.rt.entity.Employee;
import com.rt.exception.EmployeeNotFoundException;
import com.rt.mapper.EmpMapper;

@Service
public class EmpServiceImpl implements EmpService {
     @PersistenceContext
	private EntityManager entityManager;

	@Autowired
	EmpRepo empRepo;

	@Autowired
	EmpMapper empMapper;

	@Override
	public boolean addEmp(EmpReqDto e) {
		Employee employee = empMapper.toEmployee(e);
		employee.setDelete(true);
		Employee emp = empRepo.save(employee);
		if (emp != null) {
			return true;
		}
		return false;

	}

	@Override
	public void updateEmp(EmpReqDto e) {
		Employee employee = empMapper.toEmployee(e);
		empRepo.save(employee);

	}

//	@Override
//	public List<EmpResDto> getAll() {
//		List<Employee> employee = empRepo.findAll();
//		List<EmpResDto> dto = employee.stream().map(emp -> empMapper.toDto(emp)).toList();
//		return dto;
//	}

@Override
public List<EmpResDto> getAll() {
	List<Employee> employee = empRepo.findAll();
	List<EmpResDto> dto = employee.stream().
			map(e->empMapper.toDto(e)).toList();

//	List<Employee> employee = empRepo.findAll();
//	List<EmpResDto> dto=employee.stream()
//			.sorted(Comparator.comparing(Employee::getSalary).reversed())
//			.map(empMapper::toDto)
//			.toList();
	return dto;
}

	@Override
	public EmpResDto getByID(int id) {
		Employee emp = empRepo.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

		EmpResDto dto = empMapper.toDto(emp);
		return dto;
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

	@Override
	public String checkStudent(int id) {

		StoredProcedureQuery query =
				entityManager.createStoredProcedureQuery("check_emp");

		query.registerStoredProcedureParameter("emp_id", Integer.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("emp_status", String.class, ParameterMode.OUT);

		query.setParameter("emp_id", id);
		query.execute();
		return (String) query.getOutputParameterValue("emp_status");
	}

}
