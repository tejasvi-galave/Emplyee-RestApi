package com.rt.contrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rt.Service.EmpService;
import com.rt.dto.EmpReqDto;
import com.rt.dto.EmpResDto;
import com.rt.exception.EmployeeNotFoundException;

@RestController
@RequestMapping("/employee")
public class EmpController {



	//setter injection
//	EmpService empService;
//    @Autowired
//	public void setEmpService(EmpService empService) {
//		this.empService = empService;
//	}
  //constructor injection
	 private final EmpService empService;

    public EmpController(EmpService empService) {
        this.empService = empService;
    }


    @PostMapping("/add")
	public ResponseEntity<Boolean> addEmp(@RequestBody EmpReqDto e) {
		Boolean saved = empService.addEmp(e);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PostMapping("/update")
	public ResponseEntity<Void> updateEmp(@RequestBody EmpReqDto e) {
		empService.updateEmp(e);
		return ResponseEntity.ok().build();
	}

	@GetMapping("/all")
	public ResponseEntity<List<EmpResDto>> getAll() {
		return ResponseEntity.ok(empService.getAll());
	}

	@GetMapping("/find-by-id/{id}")
	public ResponseEntity<EmpResDto> getByID(@PathVariable int id) {
		EmpResDto dto = empService.getByID(id);
		System.out.print(dto.getEmail());
		return ResponseEntity.ok(dto);
	}

	@DeleteMapping("/delete-emp/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
		empService.deleteEmployee(id);
		return ResponseEntity.ok().build();
	}

//	@ExceptionHandler(EmployeeNotFoundException.class)
//	public ResponseEntity<String> handleEmployeeNotFound(EmployeeNotFoundException ex) {
//		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
//	}

	@GetMapping("/check/{id}")
	public String checkStudent(@PathVariable int id) {
		return empService.checkStudent(id);
	}

}
