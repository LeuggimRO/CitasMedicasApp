package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Especialidad;
import com.citasmedicas.citas.repository.EspecialidadRepository;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadService {

    @Autowired
    private EspecialidadRepository repo;

    public Especialidad guardar (Especialidad e){
        return repo.save(e);
    }

    public List<Especialidad> listar(){
        return repo.findAll();
    }

    public Especialidad editar(int id, Especialidad especialidad) {

        Especialidad existente = repo.findById(id).orElse(null);

        if (existente == null) {
            throw new RuntimeException("Especialidad no encontrada");
        }

        existente.setNombre(especialidad.getNombre());

        return repo.save(existente);


    }
    public void eliminar(int id) {

        Especialidad e = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe"));

        if (!e.getMedicos().isEmpty()) {
            throw new RuntimeException("No se puede eliminar, tiene médicos asociados");
        }

        repo.deleteById(id);
    }


}
