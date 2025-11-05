package com.fleetbridge.msrutas.controller;

import com.fleetbridge.msrutas.model.Route;
import com.fleetbridge.msrutas.repo.RouteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rutas")
public class RouteController {

    private final RouteRepository repo;
    public RouteController(RouteRepository repo){this.repo=repo;}

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Route r){ r.setStatus("Pendiente"); return ResponseEntity.ok(repo.save(r));}

    @GetMapping
    public List<Route> list(){return repo.findAll();}

    @PutMapping("/{id}/asignar")
    public ResponseEntity<?> asignar(@PathVariable Long id, @RequestBody Map<String,Long> body){
        return repo.findById(id).map(r -> {
            r.setVehicleId(body.get("vehicleId"));
            r.setDriverId(body.get("driverId"));
            r.setStatus("En Curso");
            repo.save(r);
            return ResponseEntity.ok(r);
        }).orElse(ResponseEntity.notFound().build());
    }
}
