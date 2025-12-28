package com.carlos.springboot.di.app.springboot_di.repositories;

import java.util.List;

import com.carlos.springboot.di.app.springboot_di.models.Producto;

public interface ProductoRepository {
    List<Producto> listarProductos();
    Producto buscarProductoPorId(Integer id);
}
