package com.carlos.springboot.error.springboot_error.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.carlos.springboot.error.springboot_error.exceptions.UsuarioNoEncontradoException;
import com.carlos.springboot.error.springboot_error.models.Error;

@RestControllerAdvice
public class HandlerExceptionController {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<Error> divisionParaCero(Exception ex) {
        Error error = new Error();
        error.setMensaje(ex.getMessage());
        error.setError("Error de división por cero");
        error.setEstado(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setFecha(new Date());

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        // return
        // ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(error);
    }

    @ExceptionHandler(NumberFormatException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> numberFormatException(NumberFormatException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("fecha", new Date());
        error.put("error", "Formato de número inválido");
        error.put("mensaje", ex.getMessage());
        error.put("estado", String.valueOf(HttpStatus.BAD_REQUEST.value()));

        return error;
    }

    @ExceptionHandler({ NullPointerException.class,
            HttpMessageNotWritableException.class,
            UsuarioNoEncontradoException.class })
    public ResponseEntity<Error> usuarioNoExisteException(Exception ex) {
        Error error = new Error();
        error.setMensaje(ex.getMessage());
        error.setError("El usuario o rol no existe");
        error.setEstado(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setFecha(new Date());

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<Error> noEncontrado(Exception ex) {
        Error error = new Error();
        error.setMensaje(ex.getMessage());
        error.setError("Recurso no encontrado");
        error.setEstado(HttpStatus.NOT_FOUND.value());
        error.setFecha(new Date());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
