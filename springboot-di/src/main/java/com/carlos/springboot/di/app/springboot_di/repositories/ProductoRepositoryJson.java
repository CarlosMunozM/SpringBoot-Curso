package com.carlos.springboot.di.app.springboot_di.repositories;

import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.carlos.springboot.di.app.springboot_di.models.Producto;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ProductoRepositoryJson implements ProductoRepository {

    private List<Producto> lista;

    public ProductoRepositoryJson() {
        Resource resource = new ClassPathResource("json/producto.json");
        leerValorJson(resource);
    }

    public ProductoRepositoryJson(Resource resource) {
        // Resource resource = new ClassPathResource("json/producto.json");
        leerValorJson(resource);
    }

    private void leerValorJson(Resource resource) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            lista = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Producto[].class));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Producto> listarProductos() {
        return lista;
    }

    @Override
    public Producto buscarProductoPorId(Integer id) {
        return lista.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

}
