package com.ridebooking.service.impl;

import org.springframework.stereotype.Service;

import com.ridebooking.DTO.RiderDTO;
import com.ridebooking.DTO.RiderResponseDTO;
import com.ridebooking.entity.RiderEntity;
import com.ridebooking.exception.rider.RiderAlreadyExistsException;
import com.ridebooking.exception.rider.RiderNotFoundException;
import com.ridebooking.repository.RiderRepository;
import com.ridebooking.service.RiderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RiderServiceImpl implements RiderService {

    private final RiderRepository riderRepository;

    @Override
    public RiderResponseDTO createRider(RiderDTO request) {
    	
    	
        if (riderRepository.existsByPhone(request.getPhone())) {
            throw new RiderAlreadyExistsException("Rider already exists with phone: " + request.getPhone());
        }

        RiderEntity rider = RiderEntity.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .currentLocation(request.getCurrentLocation())
                .build();

        rider = riderRepository.save(rider);
        return mapToDTO(rider);
    }

    @Override
    public RiderResponseDTO getRiderById(Long id) {
    	RiderEntity rider = riderRepository.findById(id)
                .orElseThrow(() -> new RiderNotFoundException("Rider not found: " + id));
        return mapToDTO(rider);
    }

    @Override
    public RiderResponseDTO updateRider(Long id, RiderDTO request) {
    	RiderEntity rider = riderRepository.findById(id)
                .orElseThrow(() -> new RiderNotFoundException("Rider not found: " + id));

        rider.setName(request.getName());
        rider.setEmail(request.getEmail());
        rider.setCurrentLocation(request.getCurrentLocation());

        return mapToDTO(riderRepository.save(rider));
    }

    @Override
    public void deleteRider(Long id) {
    	RiderEntity rider = riderRepository.findById(id)
                .orElseThrow(() -> new RiderNotFoundException("Rider not found: " + id));
        riderRepository.delete(rider);
    }

    private RiderResponseDTO mapToDTO(RiderEntity rider) {
        return RiderResponseDTO.builder()
                .id(rider.getId())
                .name(rider.getName())
                .phone(rider.getPhone())
                .email(rider.getEmail())
                .currentLocation(rider.getCurrentLocation())
                .build();
    }
}

