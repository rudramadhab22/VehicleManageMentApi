package com.vms.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vms.dto.VehicleAssignmentDto;
import com.vms.dto.VehicleDto;
import com.vms.entity.Vehicle;
import com.vms.repo.VehicleRepository;
@Service
public class VechileManagementServiceImpl implements VechileManagementService {
	@Autowired
	private VehicleRepository repository;

	@Override
	public VehicleDto addVehicle(VehicleDto dto) {
		Vehicle vehicle=new Vehicle();
		BeanUtils.copyProperties(dto, vehicle);
		repository.save(vehicle);
		VehicleDto dto2=new VehicleDto();
		BeanUtils.copyProperties(vehicle, dto2);
		return dto2;
	}

	@Override
	public List<VehicleDto> getAllVehicle() {
		// TODO Auto-generated method stub
		List<VehicleDto>list=new ArrayList<>();
		repository.findAll().forEach(s->{
			VehicleDto dto=new VehicleDto();
			BeanUtils.copyProperties(s,dto );
			list.add(dto);
		});
		return list;
	}

	@Override
	public VehicleDto findVehicleByVehicleNumber(String vehicleNumber) {
		Vehicle vehicle=repository.findByVehicleNumber(vehicleNumber).orElseThrow(()->new RuntimeException("vehicle not found for "+vehicleNumber));
		VehicleDto dto=new VehicleDto();
		BeanUtils.copyProperties(vehicle, dto);
		
		return dto;
	}

	@Override
	public VehicleAssignmentDto assignVehicleToCustomer(Integer cust_id, String vehicleNumber) {
		// TODO Auto-generated method stub
		return null;
	}

}
