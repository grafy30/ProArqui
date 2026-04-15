package com.proarqui.repository.impl;
import com.proarqui.config.DBConnection;
import com.proarqui.entity.Perfil;
import com.proarqui.repository.PerfilRepository;

import java.sql.*;
import java.util.Optional;
/**
 * @author Wilson
 */
public class PerfilRepositoryImpl implements PerfilRepository {

    private static final String INSERT_SQL =
            "INSERT INTO perfiles (id_usuario, nombres, nickname, foto_url) VALUES (?, ?, ?, ?)";

    private static final String FIND_BY_ID_USUARIO_SQL =
            "SELECT id_usuario, nombres, nickname, foto_url FROM perfiles WHERE id_usuario = ?";

    private static final String UPDATE_SQL =
            "UPDATE perfiles SET nombres = ?, nickname = ?, foto_url = ? WHERE id_usuario = ?";

    @Override
    public boolean save(Perfil perfil) throws SQLException {
        try (Connection connection = DBConnection.getConnection()) {
            return save(perfil, connection);
        }
    }

    @Override
    public boolean save(Perfil perfil, Connection connection) throws SQLException {
        try (PreparedStatement ps = connection.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, perfil.getIdUsuario());
            ps.setString(2, perfil.getNombres());
            ps.setString(3, perfil.getNickname());
            ps.setString(4, perfil.getFotoUrl());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Perfil> findByIdUsuario(Integer idUsuario) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(FIND_BY_ID_USUARIO_SQL)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Perfil perfil = new Perfil();
                    perfil.setIdUsuario(rs.getInt("id_usuario"));
                    perfil.setNombres(rs.getString("nombres"));
                    perfil.setNickname(rs.getString("nickname"));
                    perfil.setFotoUrl(rs.getString("foto_url"));
                    return Optional.of(perfil);
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean update(Perfil perfil) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, perfil.getNombres());
            ps.setString(2, perfil.getNickname());
            ps.setString(3, perfil.getFotoUrl());
            ps.setInt(4, perfil.getIdUsuario());

            return ps.executeUpdate() > 0;
        }
    }
}