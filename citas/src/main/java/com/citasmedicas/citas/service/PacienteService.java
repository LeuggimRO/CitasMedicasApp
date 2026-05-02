package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.repository.PacienteRepository;
import com.citasmedicas.citas.service.CitasService;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repo;

    public Paciente guardar (Paciente p){
        return repo.save(p);
    }

    public List<Paciente> listar(){
        return repo.findAll();
    }

}
