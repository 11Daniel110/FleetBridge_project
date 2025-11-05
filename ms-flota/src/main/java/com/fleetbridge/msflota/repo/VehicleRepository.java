package com.fleetbridge.msflota.repo;

import com.fleetbridge.msflota.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {}
