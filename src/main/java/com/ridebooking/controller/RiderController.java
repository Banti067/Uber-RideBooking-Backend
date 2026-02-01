package com.ridebooking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ridebooking.DTO.RiderDTO;
import com.ridebooking.DTO.RiderResponseDTO;
import com.ridebooking.service.RiderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/riders")
@RequiredArgsConstructor
public class RiderController {

	private final RiderService riderService;

	@PostMapping("/create")
	public ResponseEntity<RiderResponseDTO> createRider(@RequestBody RiderDTO request) {
		return new ResponseEntity<>(riderService.createRider(request), HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<RiderResponseDTO> getRider(@PathVariable Long id) {
		return ResponseEntity.ok(riderService.getRiderById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<RiderResponseDTO> updateRider(@PathVariable Long id, @RequestBody RiderDTO request) {
		return ResponseEntity.ok(riderService.updateRider(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteRider(@PathVariable Long id) {
		riderService.deleteRider(id);
		return ResponseEntity.ok("Rider deleted successfully");
	}
}
