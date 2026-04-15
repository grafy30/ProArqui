package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.CotizacionServicio;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.repository.CotizacionServicioRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class CotizacionServicioRepositoryImpl implements CotizacionServicioRepository {

    private static final String INSERT_SQL
            = "INSERT INTO cotizaciones_servicios ("
            + "id_cliente, id_servicio, titulo_proyecto, ubicacion, presupuesto_estimado, "
            + "fecha_inicio_deseada, descripcion_proyecto, area_aproximada, numero_ambientes, "
            + "servicios_adicionales, telefono_contacto, horario_contacto, comentarios_adicionales, "
            + "estado_cotizacion, precio_cotizado, observaciones_admin) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_RESPUESTA_ADMIN_SQL
            = "UPDATE cotizaciones_servicios SET estado_cotizacion = ?, precio_cotizado = ?, "
            + "observaciones_admin = ?, fecha_respuesta = CURRENT_TIMESTAMP "
            + "WHERE id_cotizacion = ?";

    private static final String FIND_BY_ID_SQL
            = "SELECT * FROM cotizaciones_servicios WHERE id_cotizacion = ?";

    private static final String FIND_BY_CLIENTE_SQL
            = "SELECT * FROM cotizaciones_servicios WHERE id_cliente = ? ORDER BY fecha_solicitud DESC";

    private static final String FIND_ALL_SQL
            = "SELECT * FROM cotizaciones_servicios ORDER BY fecha_solicitud DESC";

    @Override
    public boolean save(CotizacionServicio cotizacion) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, cotizacion.getIdCliente());
            ps.setInt(2, cotizacion.getIdServicio());
            ps.setString(3, cotizacion.getTituloProyecto());
            ps.setString(4, cotizacion.getUbicacion());

            if (cotizacion.getPresupuestoEstimado() != null) {
                ps.setBigDecimal(5, cotizacion.getPresupuestoEstimado());
            } else {
                ps.setNull(5, Types.DECIMAL);
            }

            if (cotizacion.getFechaInicioDeseada() != null) {
                ps.setDate(6, cotizacion.getFechaInicioDeseada());
            } else {
                ps.setNull(6, Types.DATE);
            }

            ps.setString(7, cotizacion.getDescripcionProyecto());

            if (cotizacion.getAreaAproximada() != null) {
                ps.setBigDecimal(8, cotizacion.getAreaAproximada());
            } else {
                ps.setNull(8, Types.DECIMAL);
            }

            if (cotizacion.getNumeroAmbientes() != null) {
                ps.setInt(9, cotizacion.getNumeroAmbientes());
            } else {
                ps.setNull(9, Types.INTEGER);
            }

            ps.setString(10, cotizacion.getServiciosAdicionales());
            ps.setString(11, cotizacion.getTelefonoContacto());
            ps.setString(12, cotizacion.getHorarioContacto());
            ps.setString(13, cotizacion.getComentariosAdicionales());
            ps.setString(14, EnumMapper.toString(cotizacion.getEstadoCotizacion()));

            if (cotizacion.getPrecioCotizado() != null) {
                ps.setBigDecimal(15, cotizacion.getPrecioCotizado());
            } else {
                ps.setNull(15, Types.DECIMAL);
            }

            ps.setString(16, cotizacion.getObservacionesAdmin());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<CotizacionServicio> findById(Integer idCotizacion) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idCotizacion);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<CotizacionServicio> findByCliente(Integer idCliente) throws SQLException {
        List<CotizacionServicio> lista = new ArrayList<>();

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
    public List<CotizacionServicio> findAll() throws SQLException {
        List<CotizacionServicio> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public boolean updateRespuestaAdmin(CotizacionServicio cotizacion) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return updateRespuestaAdmin(conn, cotizacion);
        }
    }

    @Override
    public boolean updateRespuestaAdmin(Connection conn, CotizacionServicio cotizacion) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(UPDATE_RESPUESTA_ADMIN_SQL)) {

            ps.setString(1, EnumMapper.toString(cotizacion.getEstadoCotizacion()));

            if (cotizacion.getPrecioCotizado() != null) {
                ps.setBigDecimal(2, cotizacion.getPrecioCotizado());
            } else {
                ps.setNull(2, Types.DECIMAL);
            }

            ps.setString(3, cotizacion.getObservacionesAdmin());
            ps.setInt(4, cotizacion.getIdCotizacion());

            return ps.executeUpdate() > 0;
        }
    }

    private CotizacionServicio mapRow(ResultSet rs) throws SQLException {
        CotizacionServicio c = new CotizacionServicio();
        c.setIdCotizacion(rs.getInt("id_cotizacion"));
        c.setIdCliente(rs.getInt("id_cliente"));
        c.setIdServicio(rs.getInt("id_servicio"));
        c.setTituloProyecto(rs.getString("titulo_proyecto"));
        c.setUbicacion(rs.getString("ubicacion"));
        c.setPresupuestoEstimado(rs.getBigDecimal("presupuesto_estimado"));
        c.setFechaInicioDeseada(rs.getDate("fecha_inicio_deseada"));
        c.setDescripcionProyecto(rs.getString("descripcion_proyecto"));
        c.setAreaAproximada(rs.getBigDecimal("area_aproximada"));

        int ambientes = rs.getInt("numero_ambientes");
        if (rs.wasNull()) {
            c.setNumeroAmbientes(null);
        } else {
            c.setNumeroAmbientes(ambientes);
        }

        c.setServiciosAdicionales(rs.getString("servicios_adicionales"));
        c.setTelefonoContacto(rs.getString("telefono_contacto"));
        c.setHorarioContacto(rs.getString("horario_contacto"));
        c.setComentariosAdicionales(rs.getString("comentarios_adicionales"));
        c.setEstadoCotizacion(EnumMapper.fromString(EstadoCotizacion.class, rs.getString("estado_cotizacion")));
        c.setPrecioCotizado(rs.getBigDecimal("precio_cotizado"));
        c.setObservacionesAdmin(rs.getString("observaciones_admin"));
        c.setFechaSolicitud(rs.getTimestamp("fecha_solicitud"));
        c.setFechaRespuesta(rs.getTimestamp("fecha_respuesta"));
        c.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        return c;
    }
}
