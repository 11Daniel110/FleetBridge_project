package com.fleetbridge.msflota.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String plate;
    private String model;
    private String status; // Activo, En Mantenimiento, Fuera de Servicio

    public Vehicle() {}
    public Vehicle(String plate, String model, String status) { this.plate=plate; this.model=model; this.status=status; }

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getPlate(){return plate;}
    public void setPlate(String plate){this.plate=plate;}
    public String getModel(){return model;}
    public void setModel(String model){this.model=model;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
}
