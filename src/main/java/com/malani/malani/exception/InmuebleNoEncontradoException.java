package com.malani.malani.exception;

public class InmuebleNoEncontradoException extends RuntimeException {

    public InmuebleNoEncontradoException(Integer id) {
        super("No existe el inmueble con id " + id);
    }
}