package com.malani.malani.dao;

import com.malani.malani.model.Foto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FotoDAO {

    private final JdbcTemplate jdbcTemplate;

    public FotoDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Foto> findByInmueble(Integer inmuebleId) {
        String sql = "SELECT id, inmueble_id, archivo, orden FROM foto "
                + "WHERE inmueble_id = ? ORDER BY orden";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Foto foto = new Foto();
            foto.setId(rs.getInt("id"));
            foto.setInmuebleId(rs.getInt("inmueble_id"));
            foto.setArchivo(rs.getString("archivo"));
            foto.setOrden(rs.getInt("orden"));
            return foto;
        }, inmuebleId);
    }

    public void insert(Foto foto) {
        String sql = "INSERT INTO foto (inmueble_id, archivo, orden) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, foto.getInmuebleId(), foto.getArchivo(), foto.getOrden());
    }

    public void delete(Integer id) {
        jdbcTemplate.update("DELETE FROM foto WHERE id = ?", id);
    }

    public void deleteByInmueble(Integer inmuebleId) {
        jdbcTemplate.update("DELETE FROM foto WHERE inmueble_id = ?", inmuebleId);
    }
}