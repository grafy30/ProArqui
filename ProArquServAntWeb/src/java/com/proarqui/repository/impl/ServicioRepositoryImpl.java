package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.Servicio;
import com.proarqui.repository.ServicioRepository;

import java.sql.*;
import java.util.*;

/**
 * @author Wilson
 */
public class ServicioRepositoryImpl implements ServicioRepository {

    private static final String FIND_ALL_SQL
            = "SELECT id_servicio, id_categoria, nombre, descripcion, precio_base, "
            + "duracion_estimada_dias, imagen_url, is_active, created_at, updated_at "
            + "FROM servicios ORDER BY id_servicio DESC";

    private static final String FIND_ALL_ACTIVE_SQL
            = "SELECT id_servicio, id_categoria, nombre, descripcion, precio_base, "
            + "duracion_estimada_dias, imagen_url, is_active, created_at, updated_at "
            + "FROM servicios WHERE is_active = TRUE ORDER BY nombre ASC";

    private static final String FIND_BY_ID_SQL
            = "SELECT id_servicio, id_categoria, nombre, descripcion, precio_base, "
            + "duracion_estimada_dias, imagen_url, is_active, created_at, updated_at "
            + "FROM servicios WHERE id_servicio = ?";

    private static final String INSERT_SQL
            = "INSERT INTO servicios (id_categoria, nombre, descripcion, precio_base, duracion_estimada_dias, imagen_url, is_active) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL
            = "UPDATE servicios SET id_categoria = ?, nombre = ?, descripcion = ?, precio_base = ?, "
            + "duracion_estimada_dias = ?, imagen_url = ?, is_active = ? WHERE id_servicio = ?";

    private static final String DELETE_SQL
            = "DELETE FROM servicios WHERE id_servicio = ?";

    @Override
    public List<Servicio> findAll() throws SQLException {
        List<Servicio> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public List<Servicio> findAllActive() throws SQLException {
        List<Servicio> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_ACTIVE_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public Optional<Servicio> findById(Integer idServicio) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idServicio);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean save(Servicio servicio) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, servicio.getIdCategoria());
            ps.setString(2, servicio.getNombre());
            ps.setString(3, servicio.getDescripcion());
            ps.setBigDecimal(4, servicio.getPrecioBase());

            if (servicio.getDuracionEstimadaDias() != null) {
                ps.setInt(5, servicio.getDuracionEstimadaDias());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setString(6, servicio.getImagenUrl());
            ps.setBoolean(7, Boolean.TRUE.equals(servicio.getIsActive()));

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Servicio servicio) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setInt(1, servicio.getIdCategoria());
            ps.setString(2, servicio.getNombre());
            ps.setString(3, servicio.getDescripcion());
            ps.setBigDecimal(4, servicio.getPrecioBase());

            if (servicio.getDuracionEstimadaDias() != null) {
                ps.setInt(5, servicio.getDuracionEstimadaDias());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setString(6, servicio.getImagenUrl());
            ps.setBoolean(7, Boolean.TRUE.equals(servicio.getIsActive()));
            ps.setInt(8, servicio.getIdServicio());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteById(Integer idServicio) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, idServicio);
            return ps.executeUpdate() > 0;
        }
    }

    private Servicio mapRow(ResultSet rs) throws SQLException {
        Servicio servicio = new Servicio();
        servicio.setIdServicio(rs.getInt("id_servicio"));
        servicio.setIdCategoria(rs.getInt("id_categoria"));
        servicio.setNombre(rs.getString("nombre"));
        servicio.setDescripcion(rs.getString("descripcion"));
        servicio.setPrecioBase(rs.getBigDecimal("precio_base"));

        int duracion = rs.getInt("duracion_estimada_dias");
        if (rs.wasNull()) {
            servicio.setDuracionEstimadaDias(null);
        } else {
            servicio.setDuracionEstimadaDias(duracion);
        }

        servicio.setImagenUrl(rs.getString("imagen_url"));
        servicio.setIsActive(rs.getBoolean("is_active"));
        servicio.setCreatedAt(rs.getTimestamp("created_at"));
        servicio.setUpdatedAt(rs.getTimestamp("updated_at"));

        return servicio;
    }
}
