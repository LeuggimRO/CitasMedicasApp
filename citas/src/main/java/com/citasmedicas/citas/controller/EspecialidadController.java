package com.citasmedicas.citas.controller;

import com.citasmedicas.citas.model.Especialidad;
import com.citasmedicas.citas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/especialidades")
public class EspecialidadController {


    @Autowired
    private EspecialidadService service;

    @PostMapping
    public Especialidad guardar(@RequestBody Especialidad e) {
        return service.guardar(e);
    }

    @GetMapping
    public List<Especialidad> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public Especialidad editar(@PathVariable int id, @RequestBody Especialidad especialidad) {
        return service.editar(id, especialidad);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id ){
        service.eliminar(id);
    }




}
