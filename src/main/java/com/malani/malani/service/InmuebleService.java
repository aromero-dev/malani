package com.malani.malani.service;

import com.malani.malani.dao.*;
import com.malani.malani.exception.InmuebleInvalidoException;
import com.malani.malani.exception.InmuebleNoEncontradoException;
import com.malani.malani.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class InmuebleService {

    private final InmuebleDAO inmuebleDAO;
    private final FotoDAO fotoDAO;
    private final ZonaDAO zonaDAO;
    private final TipoInmuebleDAO tipoInmuebleDAO;
    private final FotoService fotoService;

    public InmuebleService(InmuebleDAO inmuebleDAO, FotoDAO fotoDAO, ZonaDAO zonaDAO,
                           TipoInmuebleDAO tipoInmuebleDAO, FotoService fotoService) {
        this.inmuebleDAO = inmuebleDAO;
        this.fotoDAO = fotoDAO;
        this.zonaDAO = zonaDAO;
        this.tipoInmuebleDAO = tipoInmuebleDAO;
        this.fotoService = fotoService;
    }

    public List<Inmueble> listAll() {
        List<Inmueble> inmuebles = inmuebleDAO.findAll();
        for (Inmueble inmueble : inmuebles) {
            List<Foto> fotos = fotoDAO.findByInmueble(inmueble.getId());
            List<Foto> principal = new ArrayList<>();
            if (!fotos.isEmpty()) {
                principal.add(fotos.get(0));
            }
            inmueble.setFotos(principal);
        }
        return inmuebles;
    }

    public Inmueble getById(Integer id) {
        Inmueble inmueble = inmuebleDAO.findById(id)
                .orElseThrow(() -> new InmuebleNoEncontradoException(id));
        inmueble.setFotos(fotoDAO.findByInmueble(id));
        return inmueble;
    }

    public List<Zona> listZonas() {
        return zonaDAO.findAll();
    }

    public List<TipoInmueble> listTipos() {
        return tipoInmuebleDAO.findAll();
    }

    @Transactional
    public Integer create(Inmueble inmueble, List<MultipartFile> archivos) {
        validar(inmueble, archivos);
        Integer id = inmuebleDAO.insert(inmueble);
        if (archivos != null && !archivos.isEmpty()) {
            fotoService.saveAll(id, archivos);
        }
        return id;
    }

    public void update(Integer id, Inmueble datos) {
        getById(id); // lanza la excepción si no existe
        validar(datos, null);
        datos.setId(id);
        inmuebleDAO.update(datos);
    }

    @Transactional
    public void delete(Integer id) {
        getById(id);
        List<Foto> fotos = fotoDAO.findByInmueble(id);
        for (Foto foto : fotos) {
            fotoService.deleteFile(foto.getArchivo());
        }
        fotoDAO.deleteByInmueble(id);
        inmuebleDAO.delete(id);
    }

    private void validar(Inmueble i, List<MultipartFile> archivos) {
        if (i.getTitulo() == null || i.getTitulo().isBlank())
            throw new InmuebleInvalidoException("El título es obligatorio");
        if (i.getTitulo().length() > 100)
            throw new InmuebleInvalidoException("El título no puede superar los 100 caracteres");
        if (i.getDescripcion() == null || i.getDescripcion().isBlank())
            throw new InmuebleInvalidoException("La descripción es obligatoria");
        if (i.getDescripcion().length() > 700)
            throw new InmuebleInvalidoException("La descripción no puede superar los 700 caracteres");
        if (i.getDireccion() == null || i.getDireccion().isBlank())
            throw new InmuebleInvalidoException("La dirección es obligatoria");
        if (i.getDireccion().length() > 100)
            throw new InmuebleInvalidoException("La dirección no puede superar los 100 caracteres");

        boolean zonaExiste = zonaDAO.findAll().stream()
                .anyMatch(z -> z.getId().equals(i.getZonaId()));
        if (!zonaExiste) throw new InmuebleInvalidoException("La zona elegida no existe");

        boolean tipoExiste = tipoInmuebleDAO.findAll().stream()
                .anyMatch(t -> t.getId().equals(i.getTipoId()));
        if (!tipoExiste) throw new InmuebleInvalidoException("El tipo de inmueble elegido no existe");

        validarOperacion(i.getPrecioVenta(), i.getMonedaVenta(), "venta");
        validarOperacion(i.getPrecioAlquiler(), i.getMonedaAlquiler(), "alquiler");

        if (i.getPrecioVenta() == null && i.getPrecioAlquiler() == null)
            throw new InmuebleInvalidoException("El inmueble tiene que estar en venta, en alquiler o en ambas");

        if (archivos != null && archivos.size() > 10)
            throw new InmuebleInvalidoException("Se pueden subir hasta 10 fotos");
    }

    private void validarOperacion(BigDecimal precio, String moneda, String operacion) {
        if ((precio == null) != (moneda == null))
            throw new InmuebleInvalidoException("En " + operacion + ", el precio y la moneda van juntos");
        if (precio != null && precio.compareTo(BigDecimal.ZERO) <= 0)
            throw new InmuebleInvalidoException("El precio de " + operacion + " tiene que ser mayor que cero");
        if (moneda != null && !moneda.equals("USD") && !moneda.equals("ARS"))
            throw new InmuebleInvalidoException("La moneda de " + operacion + " tiene que ser USD o ARS");
    }
}