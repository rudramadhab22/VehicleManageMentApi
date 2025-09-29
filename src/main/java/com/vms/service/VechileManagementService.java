package com.vms.service;

import java.util.List;

import com.vms.dto.VehicleAssignmentDto;
import com.vms.dto.VehicleDto;

public interface VechileManagementService {
	
	public VehicleDto addVehicle(VehicleDto  dto);
	public List<VehicleDto>getAllVehicle();
	public VehicleDto findVehicleByVehicleNumber(String vehicleNumber);
	public VehicleAssignmentDto assignVehicleToCustomer(Integer cust_id,String vehicleNumber);
	

}
