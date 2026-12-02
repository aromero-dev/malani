package com.malani.malani.dao;

import com.malani.malani.model.Zona;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ZonaDAO {

    private final JdbcTemplate jdbcTemplate;

    public ZonaDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Zona> findAll() {
        String sql = "SELECT id, nombre FROM zona";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Zona zona = new Zona();
            zona.setId(rs.getInt("id"));
            zona.setNombre(rs.getString("nombre"));
            return zona;
        });
    }
}