package com.carlos.springboot.di.factura.springboot_di_factura.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@RequestScope
//@JsonIgnoreProperties({"targetSource","advisors"})
public class Factura {

    @Autowired // con esto ya no hacemos la instanciacion manual de Cliente (Ej: new Cliente())
    private Cliente cliente;

    @Value("${factura.descripcion.office}")
    private String descripcion;

    @Autowired
    @Qualifier("default")
    private List<Item> listaItems;

    // Aqui los valores estan nulos
    public Factura() {
        System.out.println("Creando el componente de la factura - Constructor");
        System.out.println("Descripcion: " + descripcion);
    }

    // Aqui los valores ya estan cargados con la inyeccion de dependencias
    @PostConstruct
    public void init() {
        System.out.println("Creando el componente de la factura - PostConstruct");
        System.out.println("Descripcion: " + descripcion);
        cliente.setNombre(cliente.getNombre() + " Pepe");
        descripcion += " del cliente " + cliente.getNombre() + " " + cliente.getApellido();
    }

    // Se ejecuta antes de destruir el componente
    @PreDestroy
    public void destroy() {
        System.out.println("Destruyendo el componente Factura");
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Item> getListaItems() {
        return listaItems;
    }

    public void setListaItems(List<Item> listaItems) {
        this.listaItems = listaItems;
    }

    public Double getTotal() {
        Double total = 0.0;

        // for(Item item : listaItems) {
        // total += item.getImporte();
        // }

        total = listaItems.stream().mapToDouble(Item::getImporte).sum();

        return total;
    }
}
