package com.carlos.springboot.error.springboot_error.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.carlos.springboot.error.springboot_error.exceptions.UsuarioNoEncontradoException;
import com.carlos.springboot.error.springboot_error.models.domain.Usuario;
import com.carlos.springboot.error.springboot_error.services.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/error")
public class AppController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/app")
    public String index() {
        // int value = 100 / 0;
        int value = Integer.parseInt("10x");
        System.out.println(value);
        return "ok 200";
    }

    @GetMapping("/mostrar/{id}")
    public /* ResponseEntity<?> */ Usuario mostrar(@PathVariable(name = "id") int id) {
        Usuario usuario = usuarioService.buscarPorId(id).orElseThrow(() -> new UsuarioNoEncontradoException(
                "El usuario con ID: ".concat(String.valueOf(id)).concat(" no existe en el sistema")));
        System.out.println(usuario.getApellido());

        return usuario;
        // Optional<Usuario> optionalUsuario = usuarioService.buscarPorId(id);
        // if (optionalUsuario.isEmpty()) {
        // return ResponseEntity.notFound().build();
        // }
        // return ResponseEntity.ok(optionalUsuario.get());
    }

}
