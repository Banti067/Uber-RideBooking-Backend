package com.ridebooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridebooking.entity.RideEntity;
import com.ridebooking.util.RideStatus;

public interface RideRepository extends JpaRepository<RideEntity, Long> {

    // Get all rides for a rider
    List<RideEntity> findByRiderId(Long riderId);

    // Get all rides for a driver
    List<RideEntity> findByDriverId(Long driverId);

    // Find rides by status (REQUESTED, ACCEPTED, etc)
    List<RideEntity> findByStatus(RideStatus status);
}
