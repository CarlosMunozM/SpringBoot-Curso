package com.carlos.springboot.di.app.springboot_di.repositories;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.carlos.springboot.di.app.springboot_di.models.Producto;

// El repository se encarga de la persistencia de los datos, es decir, de obtener los datos de una base de datos o de una lista en memoria
//@Component
//@SessionScope //Cada vez que se inicie una nueva sesion se crea una nueva instancia del repository (ej. Login, usuario, etc)
//@RequestScope //Cada vez que se haga una peticion al controlador se crea una nueva instancia del repository
//@Repository("productoRepositoryImpl") //Defecto
@Primary
@Repository("productList")
public class ProductoRepositoryImpl implements ProductoRepository {

    private List<Producto> listaProductos;

    public ProductoRepositoryImpl() {
        this.listaProductos = Arrays.asList(
                new Producto(1, "Memoria corsair 32", 300.0),
                new Producto(2, "Cpu Intel Core i9", 850.0),
                new Producto(3, "Teclado Razer Mini 60%", 180.0),
                new Producto(4, "Mainboard Gigabyte", 490.0));
    }

    @Override
    public List<Producto> listarProductos() {
        return this.listaProductos;
    }

    @Override
    public Producto buscarProductoPorId(Integer id) {
        return this.listaProductos.stream()
                .filter(producto -> producto.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
