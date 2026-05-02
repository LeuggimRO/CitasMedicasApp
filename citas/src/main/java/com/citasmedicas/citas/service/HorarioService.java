package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Horario;
import com.citasmedicas.citas.repository.HorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HorarioService {

    @Autowired
    private HorarioRepository repo;

    public Horario guardar(Horario h){
        return repo.save(h);
    }

    public List<Horario> listar(){
        return repo.findAll();
    }
}
