package com.rt.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rt.dto.EmpReqDto;
import com.rt.dto.EmpResDto;

@Service
public interface EmpService {

	boolean addEmp(EmpReqDto e);

	void updateEmp(EmpReqDto e);

	List<EmpResDto> getAll();

	EmpResDto getByID(int id);

	void deleteEmp(int id);

	void deleteEmployee(int id);

	String checkStudent(int id);
}
