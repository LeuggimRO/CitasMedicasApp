package com.citasmedicas.citas.controller;

import com.citasmedicas.citas.model.Medico;
import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.service.MedicoService;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService service;

    @PostMapping
    public Medico guardar(@RequestBody Medico m) {
        return service.guardar(m);
    }

    @GetMapping
    public List<Medico> listar() {
        return service.listar();
    }
}
