package com.ipsaynan.repository;

import com.ipsaynan.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de Usuario.
 * Extiende JpaRepository, lo que nos da automáticamente
 * los métodos CRUD (save, findAll, findById, delete, etc.)
 * sin escribir SQL manualmente.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Aquí podrías agregar consultas personalizadas si las necesitas
}