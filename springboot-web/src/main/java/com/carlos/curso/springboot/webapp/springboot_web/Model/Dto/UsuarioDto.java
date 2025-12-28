package com.carlos.curso.springboot.webapp.springboot_web.Model.Dto;

import com.carlos.curso.springboot.webapp.springboot_web.Model.Usuario;

public class UsuarioDto {

    private String titulo;
    private Usuario usuario;

    public UsuarioDto() {
    }

    public UsuarioDto(String titulo, Usuario usuario) {
        this.titulo = titulo;
        this.usuario = usuario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

}
