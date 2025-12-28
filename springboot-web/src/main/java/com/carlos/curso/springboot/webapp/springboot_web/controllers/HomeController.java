package com.carlos.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({ "", "/", "/home" })
    public String home() {
        //recarga la vista home.html
        return "redirect:/detalles";

        //dentro del mismo request redirige a detalles, pero no cambia la URL, similar a ajax
        //return "forward:/detalles";
    }

}
