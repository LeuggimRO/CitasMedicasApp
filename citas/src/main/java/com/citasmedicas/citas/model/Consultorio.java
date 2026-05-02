package com.citasmedicas.citas.model;

import jakarta.persistence.*;

@Entity
public class Consultorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_consultorio;

    private String nombre;
    private String ubicacion;

    public Consultorio() {}

    public int getId_consultorio() { return id_consultorio; }
    public void setId_consultorio(int id_consultorio) { this.id_consultorio = id_consultorio; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
}
