package com.fleetbridge.msflota.controller;

import com.fleetbridge.msflota.model.Vehicle;
import com.fleetbridge.msflota.repo.VehicleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flota/vehiculos")
public class VehicleController {

    private final VehicleRepository repo;
    public VehicleController(VehicleRepository repo){this.repo=repo;}

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Vehicle v){return ResponseEntity.ok(repo.save(v));}

    @GetMapping
    public List<Vehicle> list(){return repo.findAll();}

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
}
