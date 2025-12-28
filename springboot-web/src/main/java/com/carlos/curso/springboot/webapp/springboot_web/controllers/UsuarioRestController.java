package com.carlos.curso.springboot.webapp.springboot_web.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carlos.curso.springboot.webapp.springboot_web.Model.Usuario;
import com.carlos.curso.springboot.webapp.springboot_web.Model.Dto.UsuarioDto;

@RestController
@RequestMapping("/api")
public class UsuarioRestController {

    @GetMapping("/detalles")
    public UsuarioDto detalles() {
        Usuario usuario = new Usuario("Carlos", "Muñoz");
        // El DTO se una para dar un formato específico a la respuesta,
        // en comparacion al modelo, o para incluir información adicional,
        // por ejemplo el DTO puede retormar los campos concatenados.
        // Si el DTO y el modelo son iguales, no es necesario usar un DTO.
        // En este caso, el DTO incluye un título y un usuario.
        UsuarioDto usuarioDto = new UsuarioDto();

        usuarioDto.setUsuario(usuario);
        usuarioDto.setTitulo("Hola Mundo Spring Boot");

        return usuarioDto;
    }

    @GetMapping("/listarUsuarios")
    public List<Usuario> listarUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        
        listaUsuarios.add(new Usuario("Carlos", "Muñoz"));
        listaUsuarios.add(new Usuario("Ana", "Gómez"));
        listaUsuarios.add(new Usuario("Jhon", "Doe"));
        
        /* 
        // Si se desea crear una lista de usuarios de forma más compacta, se puede usar:
        Usuario user1 = new Usuario("Carlos", "Muñoz");
        Usuario user2 = new Usuario("Ana", "Gómez");
        Usuario user3 = new Usuario("Jhon", "Doe");

        listaUsuarios = List.of(user1, user2, user3);
        */
        return listaUsuarios;
    }

    @GetMapping("/detalles-map")
    public Map<String, Object> detallesMap() {
        Usuario usuario = new Usuario("Carlos", "Muñoz");
        Map<String, Object> body = new HashMap<>();

        body.put("titulo", "Hola Mundo Spring Boot");
        body.put("usuario", usuario);
        return body;
    }
}
