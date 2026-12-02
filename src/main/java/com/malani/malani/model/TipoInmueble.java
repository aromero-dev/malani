package com.malani.malani.model;

public class TipoInmueble {

    private Integer id;
    private String nombre;

    public TipoInmueble() {
    }


    public TipoInmueble(String nombre) {
        this.nombre = nombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}