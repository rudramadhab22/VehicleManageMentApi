package com.vms.dto;

import com.vms.enums.VehicleStatus;
import com.vms.enums.VehicleType;

public class VehicleDto {
    
    private String vehicleNumber;
    private VehicleType type;
    private String brand;
    private VehicleStatus availabilityStatus;

    // Getters and Setters
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public VehicleType getType() {
        return type;
    }
    public void setType(VehicleType type) {
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public VehicleStatus getAvailabilityStatus() {
        return availabilityStatus;
    }
    public void setAvailabilityStatus(VehicleStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
