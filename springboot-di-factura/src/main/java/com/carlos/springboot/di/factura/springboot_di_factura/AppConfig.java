package com.carlos.springboot.di.factura.springboot_di_factura;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.carlos.springboot.di.factura.springboot_di_factura.models.Item;
import com.carlos.springboot.di.factura.springboot_di_factura.models.Producto;

@Configuration
@PropertySource(value = "classpath:data.properties", encoding = "UTF-8")
public class AppConfig {

    @Bean("default")
    List<Item> listaItemsFactura() {
        Producto producto1 = new Producto("Camara Sony", 800.00);
        Producto producto2 = new Producto("Bicicleta Bianchi", 1200.00);
        return Arrays.asList(new Item(producto1, 2), new Item(producto2, 4));
    }

    @Bean
    //@Primary
    List<Item> listaItemsFacturaOficina() {
        Producto producto1 = new Producto("Monitor Asus 24", 700.00);
        Producto producto2 = new Producto("Notebook Razer", 2400.00);
        Producto producto3 = new Producto("Implresora HP", 800.00);
        Producto producto4 = new Producto("Escritorio Oficina", 900.00);
        return Arrays.asList(new Item(producto1, 2), new Item(producto2, 6), new Item(producto3, 1),
                new Item(producto4, 4));
    }
}
