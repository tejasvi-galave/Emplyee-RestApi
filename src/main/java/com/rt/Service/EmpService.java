package com.rt.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rt.dto.EmpDto;

@Service
public interface EmpService {

	boolean addEmp(EmpDto e);

	void updateEmp(EmpDto e);

	List<EmpDto> getAll();

	EmpDto getByID(int id);

	void deleteEmp(int id);

	void deleteEmployee(int id);

}
