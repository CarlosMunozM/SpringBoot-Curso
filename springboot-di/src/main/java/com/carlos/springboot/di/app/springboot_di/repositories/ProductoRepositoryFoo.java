package com.carlos.springboot.di.app.springboot_di.repositories;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.carlos.springboot.di.app.springboot_di.models.Producto;

@Repository("productFoo")
public class ProductoRepositoryFoo implements ProductoRepository {

    
    @Override
    public List<Producto> listarProductos() {
        return Collections.singletonList(new Producto(1, "Monitor A", 999.0));
    }

    @Override
    public Producto buscarProductoPorId(Integer id) {
        return new Producto(id, "Monitor", 999.0);
    }


}
