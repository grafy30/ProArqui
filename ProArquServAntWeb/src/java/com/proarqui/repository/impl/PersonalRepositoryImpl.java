package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.Personal;
import com.proarqui.repository.PersonalRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class PersonalRepositoryImpl implements PersonalRepository {

    private static final String FIND_ALL_SQL
            = "SELECT id_personal, nombres, cargo, correo, telefono, foto_url, descripcion, is_active "
            + "FROM personal ORDER BY id_personal DESC";

    private static final String FIND_ALL_ACTIVE_SQL
            = "SELECT id_personal, nombres, cargo, correo, telefono, foto_url, descripcion, is_active "
            + "FROM personal WHERE is_active = TRUE ORDER BY nombres ASC";

    private static final String FIND_BY_ID_SQL
            = "SELECT id_personal, nombres, cargo, correo, telefono, foto_url, descripcion, is_active "
            + "FROM personal WHERE id_personal = ?";

    private static final String INSERT_SQL
            = "INSERT INTO personal (nombres, cargo, correo, telefono, foto_url, descripcion, is_active) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL
            = "UPDATE personal SET nombres = ?, cargo = ?, correo = ?, telefono = ?, foto_url = ?, descripcion = ?, is_active = ? "
            + "WHERE id_personal = ?";

    private static final String DELETE_SQL
            = "DELETE FROM personal WHERE id_personal = ?";

    @Override
    public List<Personal> findAll() throws SQLException {
        List<Personal> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public List<Personal> findAllActive() throws SQLException {
        List<Personal> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_ACTIVE_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public Optional<Personal> findById(Integer idPersonal) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idPersonal);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean save(Personal personal) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setString(1, personal.getNombres());
            ps.setString(2, personal.getCargo());
            ps.setString(3, personal.getCorreo());
            ps.setString(4, personal.getTelefono());
            ps.setString(5, personal.getFotoUrl());
            ps.setString(6, personal.getDescripcion());
            ps.setBoolean(7, Boolean.TRUE.equals(personal.getIsActive()));

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Personal personal) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, personal.getNombres());
            ps.setString(2, personal.getCargo());
            ps.setString(3, personal.getCorreo());
            ps.setString(4, personal.getTelefono());
            ps.setString(5, personal.getFotoUrl());
            ps.setString(6, personal.getDescripcion());
            ps.setBoolean(7, Boolean.TRUE.equals(personal.getIsActive()));
            ps.setInt(8, personal.getIdPersonal());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteById(Integer idPersonal) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, idPersonal);
            return ps.executeUpdate() > 0;
        }
    }

    private Personal mapRow(ResultSet rs) throws SQLException {
        Personal personal = new Personal();
        personal.setIdPersonal(rs.getInt("id_personal"));
        personal.setNombres(rs.getString("nombres"));
        personal.setCargo(rs.getString("cargo"));
        personal.setCorreo(rs.getString("correo"));
        personal.setTelefono(rs.getString("telefono"));
        personal.setFotoUrl(rs.getString("foto_url"));
        personal.setDescripcion(rs.getString("descripcion"));
        personal.setIsActive(rs.getBoolean("is_active"));
        return personal;
    }
}
