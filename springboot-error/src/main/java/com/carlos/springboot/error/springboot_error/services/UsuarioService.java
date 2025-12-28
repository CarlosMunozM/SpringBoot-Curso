package com.carlos.springboot.error.springboot_error.services;

import java.util.List;
import java.util.Optional;

import com.carlos.springboot.error.springboot_error.models.domain.Usuario;

public interface UsuarioService {

    List<Usuario> listarUsuarios();
    Optional<Usuario> buscarPorId(int id);

}
