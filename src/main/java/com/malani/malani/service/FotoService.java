package com.malani.malani.service;

import com.malani.malani.dao.FotoDAO;
import com.malani.malani.exception.FotoInvalidaException;
import com.malani.malani.model.Foto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class FotoService {

    private static final long PESO_MAXIMO = 10L * 1024 * 1024;

    private final FotoDAO fotoDAO;
    private final Path carpeta;

    public FotoService(FotoDAO fotoDAO,
                       @Value("${malani.fotos.carpeta}") String carpeta) {
        this.fotoDAO = fotoDAO;
        this.carpeta = Paths.get(carpeta);
    }

    public void saveAll(Integer inmuebleId, List<MultipartFile> archivos) {
        for (MultipartFile archivo : archivos) {
            validar(archivo);
        }
        try {
            Files.createDirectories(carpeta);
            int orden = 1;
            for (MultipartFile archivo : archivos) {
                String extension = "image/png".equals(archivo.getContentType()) ? ".png" : ".jpg";
                String nombre = UUID.randomUUID() + extension;
                archivo.transferTo(carpeta.resolve(nombre));
                fotoDAO.insert(new Foto(inmuebleId, nombre, orden++));
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo guardar la foto", e);
        }
    }

    public void deleteFile(String archivo) {
        try {
            Files.deleteIfExists(carpeta.resolve(archivo));
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo borrar la foto", e);
        }
    }

    private void validar(MultipartFile archivo) {
        String tipo = archivo.getContentType();
        if (!"image/jpeg".equals(tipo) && !"image/png".equals(tipo)) {
            throw new FotoInvalidaException("Las fotos tienen que ser JPG o PNG");
        }
        if (archivo.getSize() > PESO_MAXIMO) {
            throw new FotoInvalidaException("Cada foto puede pesar hasta 10 MB");
        }
    }
}