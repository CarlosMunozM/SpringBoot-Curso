package com.carlos.springboot.error.springboot_error;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.carlos.springboot.error.springboot_error.models.domain.Usuario;

@Configuration
public class AppConfig {

    @Bean
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = List.of(
                new Usuario(1, "Carlos", "Gonzalez"),
                new Usuario(2, "Ana", "Martinez"),
                new Usuario(3, "Luis", "Rodriguez"),
                new Usuario(4, "Marta", "Lopez"));
        return lista;
    }
}
