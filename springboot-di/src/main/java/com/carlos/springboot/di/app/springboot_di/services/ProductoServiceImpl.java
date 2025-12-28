package com.carlos.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.carlos.springboot.di.app.springboot_di.models.Producto;
import com.carlos.springboot.di.app.springboot_di.repositories.ProductoRepository;

//En el service va la logica de negocio, como por ejemplo aplicar impuestos a los productos
//El service se comunica con el repository para obtener los datos
//El repository se encarga de la persistencia de los datos, como por ejemplo una base de datos

//@Component
@Service
public class ProductoServiceImpl implements ProductoService {

    // private ProductoRepositoryImpl repository = new ProductoRepositoryImpl();
    // private ProductoRepositoryImpl repository;
    // private ProductoRepositoryImpl repository;

    // Con el Qualifier se especifica cual de las implementaciones se va a inyectar,
    // sin importar quien tenga la anotacion @Primary
    // LLamado con anotacion
    // @Autowired
    // @Qualifier("productFoo")

    //@Autowired
    private Environment environment;
    
    // Otra forma de inyectar valores desde un archivo de propiedades
    @Value("${config.price.tax}")
    private Double tax;

    private ProductoRepository repository;

    // Llamado con constructor
    private ProductoServiceImpl(@Qualifier("productoJson") ProductoRepository repository, Environment environment) {
        this.repository = repository;
        this.environment = environment;
    }

    @SuppressWarnings("null")
    @Override
    public List<Producto> listarProductos() {
        return repository.listarProductos().stream().map(producto -> {
            System.out.println(environment.getProperty("config.price.tax"));
            Producto productoConImpuesto = (Producto) producto.clone();
            // tambien se puede usar el valor inyectado con @Value, es decir la variable tax
            productoConImpuesto.setPrecio(producto.getPrecio() * environment.getProperty("config.price.tax", Double.class));
            return productoConImpuesto;
            
            // producto.setPrecio(producto.getPrecio() * 1.25);
            // return producto;
        }).collect(Collectors.toList());
    }

    // // Sin utilizar el Cloneable
    // // Este metodo es una alternativa para aplicar impuestos a los productos,
    // // pero no es recomendable
    // public List<Producto> listarProductos() {
    // return repository.listarProductos().stream().map(producto -> {
    // // Se crea una nueva instancia para evitar que en cada consumo del api el
    // // impuesto se incremente,
    // // ya que el objeto Producto es mutable y se puede modificar su estado
    // // es decir, se crea inmutabilidad en el objeto Producto de tal manera que el
    // // valor original no se modifica
    // // debido a que el productoConImpuesto es quien se modifica
    // // esto ocurre porque los datos estan en memoria y no en una base de datos
    // Producto productoConImpuesto = new Producto(producto.getId(),
    // producto.getNombre(), producto.getPrecio() * 1.25);
    // // producto.setPrecio(producto.getPrecio() * 1.25);
    // return productoConImpuesto;
    // }).collect(Collectors.toList());
    // }

    @Override
    public Producto buscarProductoPorId(Integer id) {
        return repository.buscarProductoPorId(id);
    }
}
