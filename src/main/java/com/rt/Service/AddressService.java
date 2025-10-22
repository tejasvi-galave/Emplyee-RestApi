package com.rt.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rt.dto.AddressReqDto;
import com.rt.dto.AddressResDto;

@Service
public interface AddressService {

	boolean saveAddress(AddressReqDto addressDto);

	List<AddressResDto> getAll();

}
