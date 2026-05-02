package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Consultorio;
import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.repository.ConsultorioRepository;
import com.citasmedicas.citas.repository.PacienteRepository;
import com.citasmedicas.citas.service.CitasService;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultorioService {

    @Autowired
    private ConsultorioRepository repo;

    public Consultorio guardar (Consultorio c){
        return repo.save(c);
    }

    public List<Consultorio> listar(){
        return repo.findAll();
    }

}
