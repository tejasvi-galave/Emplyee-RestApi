package com.rt.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.Repository.AddressRepository;
import com.rt.Service.AddressService;
import com.rt.dto.AddressReqDto;
import com.rt.dto.AddressResDto;
import com.rt.entity.Address;
import com.rt.mapper.AddressMapper;

@Service
public class AddressServiceImpl implements AddressService {
	@Autowired
	AddressRepository addressRepository;
	@Autowired
	AddressMapper addressMapper;

	@Override
	public boolean saveAddress(AddressReqDto addressDto) {
		Address address = addressMapper.toEntity(addressDto);
		Address isAdded = addressRepository.save(address);
		if (isAdded != null) {
			return true;
		} else {
			return false;
		}

	}

	@Override
	public List<AddressResDto> getAll() {
		List<Address> ad = addressRepository.findAll();
		return ad.stream().map(address -> addressMapper.toDto(address)).toList();
	}

}
