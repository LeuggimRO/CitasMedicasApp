package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Citas;

import com.citasmedicas.citas.repository.CitaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitasService {

    @Autowired
    private CitaRepository repo;

    public Citas guardar (Citas c){
        return repo.save(c);
    }

    public List<Citas> listar(){
        return repo.findAll();
    }

}
