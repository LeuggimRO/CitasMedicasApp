package com.citasmedicas.citas.controller;

import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping
    public Paciente guardar(@RequestBody Paciente p) {
        return service.guardar(p);
    }

    @GetMapping
    public List<Paciente> listar() {
        return service.listar();
    }
}
