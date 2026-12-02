package com.malani.malani.controller;

import com.malani.malani.model.Inmueble;
import com.malani.malani.model.TipoInmueble;
import com.malani.malani.model.Zona;
import com.malani.malani.service.InmuebleService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class InmuebleController {

    private final InmuebleService inmuebleService;

    public InmuebleController(InmuebleService inmuebleService) {
        this.inmuebleService = inmuebleService;
    }

    @InitBinder("inmueble")
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("fotos");
    }

    @GetMapping("/api/inmuebles")
    public List<Inmueble> list() {
        return inmuebleService.listAll();
    }

    @GetMapping("/api/inmuebles/{id}")
    public Inmueble get(@PathVariable Integer id) {
        return inmuebleService.getById(id);
    }

    @GetMapping("/api/zonas")
    public List<Zona> listZonas() {
        return inmuebleService.listZonas();
    }

    @GetMapping("/api/tipos")
    public List<TipoInmueble> listTipos() {
        return inmuebleService.listTipos();
    }

    @PostMapping("/api/inmuebles")
    @ResponseStatus(HttpStatus.CREATED)
    public Integer create(@ModelAttribute Inmueble inmueble,
                          @RequestParam(value = "fotos", required = false) List<MultipartFile> fotos) {
        return inmuebleService.create(inmueble, fotos);
    }

    @PutMapping("/api/inmuebles/{id}")
    public void update(@PathVariable Integer id, @RequestBody Inmueble inmueble) {
        inmuebleService.update(id, inmueble);
    }

    @DeleteMapping("/api/inmuebles/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        inmuebleService.delete(id);
    }
}