package com.carlos.springboot.di.app.springboot_di.services;

import java.util.List;

import com.carlos.springboot.di.app.springboot_di.models.Producto;

public interface ProductoService {

    List<Producto> listarProductos();
    Producto buscarProductoPorId(Integer id);
}
