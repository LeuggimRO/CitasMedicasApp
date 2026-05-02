package com.citasmedicas.citas.controller;


import com.citasmedicas.citas.model.Horario;
import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.service.HorarioService;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/horarios")
public class HorarioController {
    @Autowired
    private HorarioService service;

    @PostMapping
    public Horario guardar(@RequestBody Horario h) {
        return service.guardar(h);
    }

    @GetMapping
    public List<Horario> listar() {
        return service.listar();
    }
}
