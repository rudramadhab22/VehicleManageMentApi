package com.vms.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vms.entity.Vehicle;



public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
   public Optional<Vehicle>findByVehicleNumber(String vehicleNumber);
}
