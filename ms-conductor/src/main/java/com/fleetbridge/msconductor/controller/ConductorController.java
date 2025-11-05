package com.fleetbridge.msconductor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/conductor")
public class ConductorController {

    // For simplicity, conductor service will proxy to MS_Rutas / MS_Flota via direct calls in real app.
    @GetMapping("/{conductorId}/asignacion")
    public ResponseEntity<?> getAsignacion(@PathVariable Long conductorId){
        // Placeholder response: in production this should call MS_Rutas and MS_Flota
        return ResponseEntity.ok(Map.of("conductorId", conductorId, "route", Map.of("id", 1, "origin","A","destination","B"), "vehicle", Map.of("id",1,"plate","ABC123","status","Activo")));
    }
}
