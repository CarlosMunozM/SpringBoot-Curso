package com.carlos.springboot.di.app.springboot_di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.Resource;

import com.carlos.springboot.di.app.springboot_di.repositories.ProductoRepository;
import com.carlos.springboot.di.app.springboot_di.repositories.ProductoRepositoryJson;

@Configuration
@PropertySource("classpath:config.properties")
public class AppConfig {

    @Value("classpath:json/producto.json")
    private Resource resource;

    @Bean("productoJson")
    public ProductoRepository productoRepositoryJson() {
        //return new ProductoRepositoryJson();
        return new ProductoRepositoryJson(resource);
    }

}
