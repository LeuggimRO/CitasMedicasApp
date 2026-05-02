package com.citasmedicas.citas.model;

import jakarta.persistence.*;

@Entity
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_horario;

    private String dia;
    private String hora_inicio;
    private String hora_fin;

    @ManyToOne
    @JoinColumn(name = "id_medico")
    private Medico medico;

    public Horario() {}

    public Integer getId_horario() { return id_horario; }
    public void setId_horario(int id_horario) { this.id_horario = id_horario; }

    public String getDia() { return dia; }
    public void setDia(String dia) { this.dia = dia; }

    public String getHora_inicio() { return hora_inicio; }
    public void setHora_inicio(String hora_inicio) { this.hora_inicio = hora_inicio; }

    public String getHora_fin() { return hora_fin; }
    public void setHora_fin(String hora_fin) { this.hora_fin = hora_fin; }

    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
}
