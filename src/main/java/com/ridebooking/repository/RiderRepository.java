package com.ridebooking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridebooking.entity.RiderEntity;

public interface RiderRepository extends JpaRepository<RiderEntity, Long> {

	Optional<RiderEntity> findByPhone(String phone);

	Optional<RiderEntity> findByEmail(String email);

	boolean existsByPhone(String phone);

	boolean existsByEmail(String email);
}
