package com.ridebooking.DTO;

import com.ridebooking.util.RideStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideResponseDTO {

    private Long rideId;
    private Long riderId;
    private Long driverId;

    private String source;
    private String destination;
    private Double fare;
    private RideStatus status;
}
