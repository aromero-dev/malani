package com.malani.malani.dao;

import com.malani.malani.model.Inmueble;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class InmuebleDAO {

    private final JdbcTemplate jdbcTemplate;

    public InmuebleDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    private final RowMapper<Inmueble> mapper = (rs, rowNum) -> {
        Inmueble inmueble = new Inmueble();
        inmueble.setId(rs.getInt("id"));
        inmueble.setTitulo(rs.getString("titulo"));
        inmueble.setDescripcion(rs.getString("descripcion"));
        inmueble.setDireccion(rs.getString("direccion"));
        inmueble.setZonaId(rs.getInt("zona_id"));
        inmueble.setTipoId(rs.getInt("tipo_id"));
        inmueble.setPrecioVenta(rs.getBigDecimal("precio_venta"));
        inmueble.setMonedaVenta(rs.getString("moneda_venta"));
        inmueble.setPrecioAlquiler(rs.getBigDecimal("precio_alquiler"));
        inmueble.setMonedaAlquiler(rs.getString("moneda_alquiler"));
        return inmueble;
    };

    public List<Inmueble> findAll() {
        return jdbcTemplate.query("SELECT * FROM inmueble", mapper);
    }

    public Optional<Inmueble> findById(Integer id) {
        List<Inmueble> lista = jdbcTemplate.query(
                "SELECT * FROM inmueble WHERE id = ?", mapper, id);
        return lista.stream().findFirst();
    }

    public Integer insert(Inmueble i) {
        String sql = "INSERT INTO inmueble (titulo, descripcion, direccion, zona_id, tipo_id, "
                + "precio_venta, moneda_venta, precio_alquiler, moneda_alquiler) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, i.getTitulo());
            ps.setString(2, i.getDescripcion());
            ps.setString(3, i.getDireccion());
            ps.setInt(4, i.getZonaId());
            ps.setInt(5, i.getTipoId());
            ps.setBigDecimal(6, i.getPrecioVenta());
            ps.setString(7, i.getMonedaVenta());
            ps.setBigDecimal(8, i.getPrecioAlquiler());
            ps.setString(9, i.getMonedaAlquiler());
            return ps;
        }, keyHolder);
        return keyHolder.getKey().intValue();
    }

    public void update(Inmueble i) {
        String sql = "UPDATE inmueble SET titulo = ?, descripcion = ?, direccion = ?, "
                + "zona_id = ?, tipo_id = ?, precio_venta = ?, moneda_venta = ?, "
                + "precio_alquiler = ?, moneda_alquiler = ? WHERE id = ?";
        jdbcTemplate.update(sql, i.getTitulo(), i.getDescripcion(), i.getDireccion(),
                i.getZonaId(), i.getTipoId(), i.getPrecioVenta(), i.getMonedaVenta(),
                i.getPrecioAlquiler(), i.getMonedaAlquiler(), i.getId());
    }

    public void delete(Integer id) {
        jdbcTemplate.update("DELETE FROM inmueble WHERE id = ?", id);
    }
}