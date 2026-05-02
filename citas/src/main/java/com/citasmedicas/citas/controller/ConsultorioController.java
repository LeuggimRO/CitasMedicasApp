package com.citasmedicas.citas.controller;


import com.citasmedicas.citas.model.Consultorio;
import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.service.ConsultorioService;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/consultorios")
public class ConsultorioController {

    @Autowired
    private ConsultorioService service;

    @PostMapping
    public Consultorio guardar(@RequestBody Consultorio c) {
        return service.guardar(c);
    }

    @GetMapping
    public List<Consultorio> listar() {
        return service.listar();
    }
}
