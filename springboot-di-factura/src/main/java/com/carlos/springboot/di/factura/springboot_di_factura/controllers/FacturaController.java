package com.carlos.springboot.di.factura.springboot_di_factura.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.micrometer.metrics.autoconfigure.MetricsProperties.Web.Client;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carlos.springboot.di.factura.springboot_di_factura.models.Cliente;
import com.carlos.springboot.di.factura.springboot_di_factura.models.Factura;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/factura")
public class FacturaController {

    @Autowired
    private Factura factura;

    @GetMapping("/mostrar")
    public Factura mostrar() {
        Factura fac = new Factura();
        Cliente c = new Cliente();
        c.setNombre(factura.getCliente().getNombre());
        c.setApellido(factura.getCliente().getApellido());

        fac.setCliente(c);
        fac.setDescripcion(factura.getDescripcion());
        fac.setListaItems(factura.getListaItems());
        return fac;
    }
}
