package com.proarqui.repository.impl;
import com.proarqui.config.DBConnection;
import com.proarqui.entity.CategoriaServicio;
import com.proarqui.repository.CategoriaServicioRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 * @author Wilson
 */
public class CategoriaServicioRepositoryImpl implements CategoriaServicioRepository {

    private static final String FIND_ALL_SQL =
            "SELECT id_categoria, nombre, descripcion, imagen_url, color_hex, orden_visual, is_active " +
            "FROM categorias_servicio ORDER BY orden_visual ASC, nombre ASC";

    private static final String FIND_ALL_ACTIVE_SQL =
            "SELECT id_categoria, nombre, descripcion, imagen_url, color_hex, orden_visual, is_active " +
            "FROM categorias_servicio WHERE is_active = TRUE ORDER BY orden_visual ASC, nombre ASC";

    private static final String FIND_BY_ID_SQL =
            "SELECT id_categoria, nombre, descripcion, imagen_url, color_hex, orden_visual, is_active " +
            "FROM categorias_servicio WHERE id_categoria = ?";

    private static final String INSERT_SQL =
            "INSERT INTO categorias_servicio (nombre, descripcion, imagen_url, color_hex, orden_visual, is_active) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE categorias_servicio SET nombre = ?, descripcion = ?, imagen_url = ?, color_hex = ?, " +
            "orden_visual = ?, is_active = ? WHERE id_categoria = ?";

    private static final String DELETE_SQL =
            "DELETE FROM categorias_servicio WHERE id_categoria = ?";

    @Override
    public List<CategoriaServicio> findAll() throws SQLException {
        List<CategoriaServicio> lista = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(FIND_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public List<CategoriaServicio> findAllActive() throws SQLException {
        List<CategoriaServicio> lista = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(FIND_ALL_ACTIVE_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public Optional<CategoriaServicio> findById(Integer idCategoria) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idCategoria);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean save(CategoriaServicio categoria) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_SQL)) {

            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());
            ps.setString(3, categoria.getImagenUrl());
            ps.setString(4, categoria.getColorHex());
            ps.setInt(5, categoria.getOrdenVisual() != null ? categoria.getOrdenVisual() : 0);
            ps.setBoolean(6, Boolean.TRUE.equals(categoria.getIsActive()));

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(CategoriaServicio categoria) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());
            ps.setString(3, categoria.getImagenUrl());
            ps.setString(4, categoria.getColorHex());
            ps.setInt(5, categoria.getOrdenVisual() != null ? categoria.getOrdenVisual() : 0);
            ps.setBoolean(6, Boolean.TRUE.equals(categoria.getIsActive()));
            ps.setInt(7, categoria.getIdCategoria());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteById(Integer idCategoria) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, idCategoria);
            return ps.executeUpdate() > 0;
        }
    }

    private CategoriaServicio mapRow(ResultSet rs) throws SQLException {
        CategoriaServicio categoria = new CategoriaServicio();
        categoria.setIdCategoria(rs.getInt("id_categoria"));
        categoria.setNombre(rs.getString("nombre"));
        categoria.setDescripcion(rs.getString("descripcion"));
        categoria.setImagenUrl(rs.getString("imagen_url"));
        categoria.setColorHex(rs.getString("color_hex"));
        categoria.setOrdenVisual(rs.getInt("orden_visual"));
        categoria.setIsActive(rs.getBoolean("is_active"));
        return categoria;
    }
}