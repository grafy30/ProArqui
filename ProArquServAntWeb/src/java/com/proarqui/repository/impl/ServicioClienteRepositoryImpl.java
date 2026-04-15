package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.ServicioCliente;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.repository.ServicioClienteRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class ServicioClienteRepositoryImpl implements ServicioClienteRepository {

    private static final String FIND_ALL_SQL
            = "SELECT * FROM servicios_cliente ORDER BY fecha_contratacion DESC";

    private static final String FIND_BY_CLIENTE_SQL
            = "SELECT * FROM servicios_cliente WHERE id_cliente = ? ORDER BY fecha_contratacion DESC";

    private static final String FIND_BY_ID_SQL
            = "SELECT * FROM servicios_cliente WHERE id_servicio_cliente = ?";

    private static final String EXISTS_BY_ID_COTIZACION_SQL
            = "SELECT 1 FROM servicios_cliente WHERE id_cotizacion = ? LIMIT 1";

    private static final String INSERT_SQL
            = "INSERT INTO servicios_cliente ("
            + "id_cliente, id_servicio, id_personal_asignado, id_venta, id_cotizacion, fecha_inicio, fecha_fin, estado, "
            + "precio_final, detalles, calificacion, comentarios) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL
            = "UPDATE servicios_cliente SET "
            + "id_cliente = ?, id_servicio = ?, id_personal_asignado = ?, id_venta = ?, id_cotizacion = ?, "
            + "fecha_inicio = ?, fecha_fin = ?, estado = ?, precio_final = ?, detalles = ?, "
            + "calificacion = ?, comentarios = ? "
            + "WHERE id_servicio_cliente = ?";

    private static final String UPDATE_ESTADO_SQL
            = "UPDATE servicios_cliente SET estado = ?, updated_at = CURRENT_TIMESTAMP WHERE id_servicio_cliente = ?";

    private static final String DELETE_SQL
            = "DELETE FROM servicios_cliente WHERE id_servicio_cliente = ?";

    @Override
    public List<ServicioCliente> findAll() throws SQLException {
        List<ServicioCliente> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public List<ServicioCliente> findByCliente(Integer idCliente) throws SQLException {
        List<ServicioCliente> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_CLIENTE_SQL)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRow(rs));
                }
            }
        }

        return lista;
    }

    @Override
    public Optional<ServicioCliente> findById(Integer idServicioCliente) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idServicioCliente);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean save(ServicioCliente sc) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, sc.getIdCliente());
            ps.setInt(2, sc.getIdServicio());

            if (sc.getIdPersonalAsignado() != null) {
                ps.setInt(3, sc.getIdPersonalAsignado());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            if (sc.getIdVenta() != null) {
                ps.setInt(4, sc.getIdVenta());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            if (sc.getIdCotizacion() != null) {
                ps.setInt(5, sc.getIdCotizacion());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            if (sc.getFechaInicio() != null) {
                ps.setDate(6, sc.getFechaInicio());
            } else {
                ps.setNull(6, Types.DATE);
            }

            if (sc.getFechaFin() != null) {
                ps.setDate(7, sc.getFechaFin());
            } else {
                ps.setNull(7, Types.DATE);
            }

            ps.setString(8, EnumMapper.toString(sc.getEstado()));

            if (sc.getPrecioFinal() != null) {
                ps.setBigDecimal(9, sc.getPrecioFinal());
            } else {
                ps.setNull(9, Types.DECIMAL);
            }

            ps.setString(10, sc.getDetalles());

            if (sc.getCalificacion() != null) {
                ps.setInt(11, sc.getCalificacion());
            } else {
                ps.setNull(11, Types.INTEGER);
            }

            ps.setString(12, sc.getComentarios());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(ServicioCliente sc) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setInt(1, sc.getIdCliente());
            ps.setInt(2, sc.getIdServicio());

            if (sc.getIdPersonalAsignado() != null) {
                ps.setInt(3, sc.getIdPersonalAsignado());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            if (sc.getIdVenta() != null) {
                ps.setInt(4, sc.getIdVenta());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            if (sc.getIdCotizacion() != null) {
                ps.setInt(5, sc.getIdCotizacion());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            if (sc.getFechaInicio() != null) {
                ps.setDate(6, sc.getFechaInicio());
            } else {
                ps.setNull(6, Types.DATE);
            }

            if (sc.getFechaFin() != null) {
                ps.setDate(7, sc.getFechaFin());
            } else {
                ps.setNull(7, Types.DATE);
            }

            ps.setString(8, EnumMapper.toString(sc.getEstado()));

            if (sc.getPrecioFinal() != null) {
                ps.setBigDecimal(9, sc.getPrecioFinal());
            } else {
                ps.setNull(9, Types.DECIMAL);
            }

            ps.setString(10, sc.getDetalles());

            if (sc.getCalificacion() != null) {
                ps.setInt(11, sc.getCalificacion());
            } else {
                ps.setNull(11, Types.INTEGER);
            }

            ps.setString(12, sc.getComentarios());
            ps.setInt(13, sc.getIdServicioCliente());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteById(Integer idServicioCliente) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, idServicioCliente);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean existsByIdCotizacion(Integer idCotizacion) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(EXISTS_BY_ID_COTIZACION_SQL)) {

            ps.setInt(1, idCotizacion);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public boolean updateEstado(Integer idServicioCliente, EstadoServicioCliente estado) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_ESTADO_SQL)) {

            ps.setString(1, EnumMapper.toString(estado));
            ps.setInt(2, idServicioCliente);

            return ps.executeUpdate() > 0;
        }
    }

    private ServicioCliente mapRow(ResultSet rs) throws SQLException {
        ServicioCliente sc = new ServicioCliente();
        sc.setIdServicioCliente(rs.getInt("id_servicio_cliente"));
        sc.setIdCliente(rs.getInt("id_cliente"));
        sc.setIdServicio(rs.getInt("id_servicio"));
        sc.setIdPersonalAsignado((Integer) rs.getObject("id_personal_asignado"));
        sc.setIdVenta((Integer) rs.getObject("id_venta"));
        sc.setIdCotizacion((Integer) rs.getObject("id_cotizacion"));
        sc.setFechaContratacion(rs.getTimestamp("fecha_contratacion"));
        sc.setFechaInicio(rs.getDate("fecha_inicio"));
        sc.setFechaFin(rs.getDate("fecha_fin"));
        sc.setEstado(EnumMapper.fromString(EstadoServicioCliente.class, rs.getString("estado")));
        sc.setPrecioFinal(rs.getBigDecimal("precio_final"));
        sc.setDetalles(rs.getString("detalles"));
        sc.setCalificacion((Integer) rs.getObject("calificacion"));
        sc.setComentarios(rs.getString("comentarios"));
        sc.setCreatedAt(rs.getTimestamp("created_at"));
        sc.setUpdatedAt(rs.getTimestamp("updated_at"));
        return sc;
    }
}
