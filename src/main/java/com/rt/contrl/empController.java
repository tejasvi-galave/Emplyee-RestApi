package com.rt.contrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rt.Service.EmpService;
import com.rt.dto.EmpDto;

@RestController
@RequestMapping("/employee")
public class empController {

	@Autowired
	EmpService empService;

	@PostMapping("/add")
	public boolean addEmp(@RequestBody EmpDto e) {
		return empService.addEmp(e);
	}

	@PostMapping("/update")
	public void updateEmp(@RequestBody EmpDto e) {
		empService.updateEmp(e);
	}

	@GetMapping("get-all-emp")
	public List<EmpDto> getAll() {
		List<EmpDto> employee = empService.getAll();
		return employee;
	}

	@GetMapping("/by-id/{id}")
	public EmpDto getByID(@PathVariable int id) {
		EmpDto dto = empService.getByID(id);
		return dto;
	}

	@DeleteMapping("/delete/{id}")
	public void deleteEmp(@PathVariable int id) {
		empService.deleteEmp(id);
	}

	// soft delete
	@DeleteMapping("/delete-emp/{id}")
	public void deleteEmployee(@PathVariable int id) {
		empService.deleteEmployee(id);
	}

}
