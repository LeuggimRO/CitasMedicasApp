package com.citasmedicas.citas.controller;

import com.citasmedicas.citas.model.Citas;
import com.citasmedicas.citas.model.Paciente;
import com.citasmedicas.citas.service.CitasService;
import com.citasmedicas.citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitasService service;

    @PostMapping
    public Citas guardar(@RequestBody Citas c) {
        return service.guardar(c);
    }

    @GetMapping
    public List<Citas> listar() {
        return service.listar();
    }
}
