package com.citasmedicas.citas.controller;

import com.citasmedicas.citas.model.Usuario;
import com.citasmedicas.citas.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // REGISTRO
    @PostMapping("/registro")
    public Usuario registrar(@RequestBody Usuario usuario) {
        return service.registrar(usuario);
    }

    // LOGIN
    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario usuario) {

        Usuario u = service.login(usuario.getCorreo(), usuario.getPassword());

        if (u != null) {
            return u;
        } else {
            throw new RuntimeException("Credenciales incorrectas");
        }
    }
}
