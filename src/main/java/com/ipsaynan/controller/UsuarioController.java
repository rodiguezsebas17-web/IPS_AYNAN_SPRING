package com.ipsaynan.controller;

import com.ipsaynan.model.Usuario;
import com.ipsaynan.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para el módulo de Usuarios.
 * Expone endpoints HTTP para listar e insertar usuarios.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // GET /api/usuarios -> devuelve todos los usuarios en JSON
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // POST /api/usuarios -> inserta un nuevo usuario desde el cuerpo JSON
    @PostMapping
    public Usuario insertarUsuario(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}