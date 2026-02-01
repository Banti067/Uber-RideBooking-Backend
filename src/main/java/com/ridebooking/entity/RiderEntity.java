package com.ridebooking.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "uber_riders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uber_riderID")
    private Long id;

    @Column(name = "uber_riderName")
    private String name;

    @Column(unique = true, nullable = false,name = "uber_riderPhone")
    private String phone;

    @Column(unique = true, nullable = false,name = "uber_riderEmail")
    private String email;

    @Column(name = "uber_riderCurrentLocation")
    private String currentLocation;

    // One rider can have many rides
    @OneToMany(mappedBy = "rider", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<RideEntity> rides;

}
