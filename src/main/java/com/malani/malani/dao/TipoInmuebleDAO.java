package com.malani.malani.dao;

import com.malani.malani.model.TipoInmueble;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TipoInmuebleDAO {

    private final JdbcTemplate jdbcTemplate;

    public TipoInmuebleDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TipoInmueble> findAll() {
        String sql = "SELECT id, nombre FROM tipo_inmueble";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            TipoInmueble tipo = new TipoInmueble();
            tipo.setId(rs.getInt("id"));
            tipo.setNombre(rs.getString("nombre"));
            return tipo;
        });
    }
}