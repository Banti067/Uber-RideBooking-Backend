package com.ridebooking.entity;

import com.ridebooking.util.RideStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "uber_ride")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Many rides belong to one rider
	@ManyToOne
	@JoinColumn(name = "uber_rider_ID", nullable = false)
	private RiderEntity rider;

	// Many rides belong to one driver
	@ManyToOne
	@JoinColumn(name = "uber_driver_ID", nullable = false)
	private DriverEntity driver;

	private String source;

	private String destination;

	private Double fare;

	@Enumerated(EnumType.STRING)
	private RideStatus status;
}
