package com.citasmedicas.citas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Especialidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_especialidad;

    private String nombre;

    @OneToMany(mappedBy = "especialidad")
    @JsonIgnore
    private List<Medico> medicos;

    public Especialidad() {}

    public int getId_especialidad() { return id_especialidad; }
    public void setId_especialidad(int id_especialidad) { this.id_especialidad = id_especialidad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Medico> getMedicos() { return medicos; }
    public void setMedicos(List<Medico> medicos) { this.medicos = medicos; }
}
