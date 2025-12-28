package com.carlos.springboot.di.app.springboot_di.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.carlos.springboot.di.app.springboot_di.models.Producto;
import com.carlos.springboot.di.app.springboot_di.services.ProductoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api")
public class ProductoController {

    //private ProductoServiceImpl service = new ProductoServiceImpl();
    @Autowired
    //private ProductoServiceImpl service;
    private ProductoService service;

    @GetMapping
    public List<Producto> listarProductos() {
        return service.listarProductos();
    }

    @GetMapping("/{id}")
    public Producto buscarProductoPorId(@PathVariable Integer id) {
        return service.buscarProductoPorId(id);
    }
}
