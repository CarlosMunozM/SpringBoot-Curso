package com.carlos.springboot.error.springboot_error.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.carlos.springboot.error.springboot_error.models.domain.Usuario;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private List<Usuario> listaUsuarios;

    @Override
    public List<Usuario> listarUsuarios() {
        return listaUsuarios;
    }

    @Override
    public Optional<Usuario> buscarPorId(int id) {
        return Optional.ofNullable(listaUsuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null));
    }

}
