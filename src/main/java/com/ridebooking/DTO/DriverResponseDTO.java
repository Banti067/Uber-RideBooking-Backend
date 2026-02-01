package com.ridebooking.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverResponseDTO {

    private Long id;
    private String name;
    private String phone;
    private String vehicleNumber;
    private Boolean availability;
    private String currentLocation;
}
