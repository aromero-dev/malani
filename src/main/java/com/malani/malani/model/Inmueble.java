package com.malani.malani.model;

import java.math.BigDecimal;
import java.util.List;

public class Inmueble {

    private Integer id;
    private String titulo;
    private String descripcion;
    private String direccion;
    private Integer zonaId;
    private Integer tipoId;
    private BigDecimal precioVenta;
    private String monedaVenta;
    private BigDecimal precioAlquiler;
    private String monedaAlquiler;
    private List<Foto> fotos;

    public Inmueble() {
    }

    public Inmueble(String titulo, String descripcion, String direccion,
                    Integer zonaId, Integer tipoId,
                    BigDecimal precioVenta, String monedaVenta,
                    BigDecimal precioAlquiler, String monedaAlquiler) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.zonaId = zonaId;
        this.tipoId = tipoId;
        this.precioVenta = precioVenta;
        this.monedaVenta = monedaVenta;
        this.precioAlquiler = precioAlquiler;
        this.monedaAlquiler = monedaAlquiler;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Integer getZonaId() { return zonaId; }
    public void setZonaId(Integer zonaId) { this.zonaId = zonaId; }

    public Integer getTipoId() { return tipoId; }
    public void setTipoId(Integer tipoId) { this.tipoId = tipoId; }

    public BigDecimal getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(BigDecimal precioVenta) { this.precioVenta = precioVenta; }

    public String getMonedaVenta() { return monedaVenta; }
    public void setMonedaVenta(String monedaVenta) { this.monedaVenta = monedaVenta; }

    public BigDecimal getPrecioAlquiler() { return precioAlquiler; }
    public void setPrecioAlquiler(BigDecimal precioAlquiler) { this.precioAlquiler = precioAlquiler; }

    public String getMonedaAlquiler() { return monedaAlquiler; }
    public void setMonedaAlquiler(String monedaAlquiler) { this.monedaAlquiler = monedaAlquiler; }

    public List<Foto> getFotos() { return fotos; }
    public void setFotos(List<Foto> fotos) { this.fotos = fotos; }
}