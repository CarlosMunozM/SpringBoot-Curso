package com.carlos.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carlos.curso.springboot.webapp.springboot_web.Model.Dto.ParametrosDto;
import com.carlos.curso.springboot.webapp.springboot_web.Model.Dto.ParametrosMixDto;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/params")
public class RequestParamsController {

    @GetMapping("/mensaje")
    public ParametrosDto mensaje(
            @RequestParam(required = false, defaultValue = "Hola que tal"/* , name = "msgPer" */) String msg) {

        ParametrosDto parametro = new ParametrosDto();
        parametro.setMensaje(msg);

        return parametro;
    }

    @GetMapping("/bar")
    public ParametrosMixDto bar(@RequestParam String texto, @RequestParam Integer codigo) {
        
        ParametrosMixDto parametro = new ParametrosMixDto();
        parametro.setMensaje(texto);
        parametro.setCodigo(codigo);

        return parametro;
    }

    @GetMapping("/request")
    public ParametrosMixDto request(HttpServletRequest request) {

        Integer codigo = 0;

        try {
            codigo = Integer.parseInt(request.getParameter("codigo"));     
        } catch (NumberFormatException e) {
        }
       
        
        ParametrosMixDto parametro = new ParametrosMixDto();
        parametro.setMensaje(request.getParameter("texto"));
        parametro.setCodigo(codigo);
        
        return parametro;
    }
}
