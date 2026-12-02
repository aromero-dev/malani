package com.malani.malani.dao;

import com.malani.malani.model.Usuario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioDAO {

    private final JdbcTemplate jdbcTemplate;

    public UsuarioDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Usuario> findByUsername(String username) {
        String sql = "SELECT id, username, password_hash FROM usuario WHERE username = ?";
        List<Usuario> lista = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Usuario usuario = new Usuario();
            usuario.setId(rs.getInt("id"));
            usuario.setUsername(rs.getString("username"));
            usuario.setPasswordHash(rs.getString("password_hash"));
            return usuario;
        }, username);
        return lista.stream().findFirst();
    }
}