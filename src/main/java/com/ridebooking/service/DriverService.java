package com.ridebooking.service;

import com.ridebooking.DTO.DriverDTO;
import com.ridebooking.DTO.DriverResponseDTO;

public interface DriverService {

    DriverResponseDTO registerDriver(DriverDTO request);

    DriverResponseDTO getDriverById(Long id);

    DriverResponseDTO updateAvailability(Long id, Boolean availability);

    void deleteDriver(Long id);
}
