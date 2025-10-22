package com.rt.contrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rt.Service.AddressService;
import com.rt.dto.AddressReqDto;
import com.rt.dto.AddressResDto;

@RestController
@RequestMapping("/address")
public class AddressController {
	@Autowired
	AddressService addressService;

	@PostMapping("/add")
	public boolean saveAddress(@RequestBody AddressReqDto addressDto) {
		return addressService.saveAddress(addressDto);
	}

	@GetMapping("/all")
	public List<AddressResDto> getAll() {
		return addressService.getAll();
	}
}
