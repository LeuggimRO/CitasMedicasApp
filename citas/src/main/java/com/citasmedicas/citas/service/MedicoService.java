package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Medico;
import com.citasmedicas.citas.repository.MedicoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository repo;

    public Medico guardar (Medico m){
        return repo.save(m);
    }

    public List<Medico> listar(){
        return repo.findAll();
    }

}
