package com.rt.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressResDto {
	private int AddressId;
	private String city;
	private String state;
	private String email;
	private LocalDate date;
}
