package com.ridebooking.service;

import com.ridebooking.DTO.RiderDTO;
import com.ridebooking.DTO.RiderResponseDTO;

public interface RiderService {

    RiderResponseDTO createRider(RiderDTO request);

    RiderResponseDTO getRiderById(Long id);

    RiderResponseDTO updateRider(Long id, RiderDTO request);

    void deleteRider(Long id);
}
