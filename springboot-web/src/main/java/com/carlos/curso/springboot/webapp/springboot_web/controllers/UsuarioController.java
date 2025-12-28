package com.carlos.curso.springboot.webapp.springboot_web.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.carlos.curso.springboot.webapp.springboot_web.Model.Usuario;

@Controller
public class UsuarioController {

    @GetMapping("/detalles")
    public String detalles(Model model) {
        Usuario usuario = new Usuario("Carlos", "Muñoz", "carlos@correo.com");

        model.addAttribute("titulo", "Hola Mundo Spring Boot");
        model.addAttribute("usuario", usuario);
        return "detalles";
    }

    @GetMapping("/lista")
    public String listar(ModelMap model) {

        // model.addAttribute("listaUsuarios", listaUsuarios);
        model.addAttribute("titulo", "Listado de usuarios");
        return "lista";
    }

    // @ModelAttribute es para compartir información con todos los métodos del
    // controlador, es decir se lo puedes usar tambien en la vista /detalles
    @ModelAttribute("listaUsuarios")
    public List<Usuario> usuariosModel() {
        return Arrays.asList(
                new Usuario("Ana", "Macias", "ana@correo.com"),
                new Usuario("Juan", "Perez", "juan@correo.com"),
                new Usuario("Pedro", "Lopez"));
    }

    /*
     * public String detalles(Map<String, Object> model) {
     * model.put("titulo", "Hola Mundo Spring Boot");
     * model.put("nombre", "Carlos");
     * model.put("apellido", "Muñoz");
     * return "detalles";
     * }
     */
}
