package com.vms.dto;

import java.time.LocalDateTime;

import lombok.Data;
@Data
public class VehicleAssignmentDto {
    private String vehicleNumber;
    private Integer customerId;
    private LocalDateTime assignedDate;
    private LocalDateTime returnedDate;
}
