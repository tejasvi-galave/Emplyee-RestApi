package com.rt.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpDto {
	private int id;
	private String name;
	private String email;
	private LocalDate date;
	private boolean isDelete;
}
