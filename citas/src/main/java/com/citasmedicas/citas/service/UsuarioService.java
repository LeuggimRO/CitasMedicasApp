package com.citasmedicas.citas.service;

import com.citasmedicas.citas.model.Usuario;
import com.citasmedicas.citas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    // REGISTRAR
    public Usuario registrar(Usuario usuario) {
        return repo.save(usuario);
    }

    // LOGIN
    public Usuario login(String correo, String password) {

        Usuario u = repo.findByCorreo(correo);

        if (u != null && u.getPassword().equals(password)) {
            return u;
        }

        return null;
    }
}
