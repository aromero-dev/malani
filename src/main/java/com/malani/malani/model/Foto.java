package com.malani.malani.model;

public class Foto {

    private Integer id;
    private Integer inmuebleId;
    private String archivo;
    private Integer orden;

    public Foto() {
    }


    public Foto(Integer inmuebleId, String archivo, Integer orden) {
        this.inmuebleId = inmuebleId;
        this.archivo = archivo;
        this.orden = orden;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getInmuebleId() {
        return inmuebleId;
    }

    public void setInmuebleId(Integer inmuebleId) {
        this.inmuebleId = inmuebleId;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }
}