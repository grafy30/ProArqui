package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.dto.CotizacionVistaDTO;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.repository.CotizacionConsultaRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class CotizacionConsultaRepositoryImpl implements CotizacionConsultaRepository {

    private static final String FIND_VISTA_BY_CLIENTE_SQL
            = "SELECT c.id_cotizacion, c.id_cliente, c.id_servicio, "
            + "p.nombres AS nombre_cliente, s.nombre AS nombre_servicio, "
            + "c.titulo_proyecto, c.ubicacion, c.estado_cotizacion, "
            + "c.precio_cotizado, c.observaciones_admin, c.fecha_solicitud "
            + "FROM cotizaciones_servicios c "
            + "INNER JOIN servicios s ON c.id_servicio = s.id_servicio "
            + "INNER JOIN perfiles p ON c.id_cliente = p.id_usuario "
            + "WHERE c.id_cliente = ? "
            + "ORDER BY c.fecha_solicitud DESC";

    private static final String FIND_VISTA_ALL_SQL
            = "SELECT c.id_cotizacion, c.id_cliente, c.id_servicio, "
            + "p.nombres AS nombre_cliente, s.nombre AS nombre_servicio, "
            + "c.titulo_proyecto, c.ubicacion, c.estado_cotizacion, "
            + "c.precio_cotizado, c.observaciones_admin, c.fecha_solicitud "
            + "FROM cotizaciones_servicios c "
            + "INNER JOIN servicios s ON c.id_servicio = s.id_servicio "
            + "INNER JOIN perfiles p ON c.id_cliente = p.id_usuario "
            + "ORDER BY c.fecha_solicitud DESC";

    @Override
    public List<CotizacionVistaDTO> findVistaByCliente(Integer idCliente) throws SQLException {
        List<CotizacionVistaDTO> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_VISTA_BY_CLIENTE_SQL)) {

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
    public List<CotizacionVistaDTO> findVistaAll() throws SQLException {
        List<CotizacionVistaDTO> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_VISTA_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    private CotizacionVistaDTO mapRow(ResultSet rs) throws SQLException {
        CotizacionVistaDTO dto = new CotizacionVistaDTO();
        dto.setIdCotizacion(rs.getInt("id_cotizacion"));
        dto.setIdCliente(rs.getInt("id_cliente"));
        dto.setIdServicio(rs.getInt("id_servicio"));
        dto.setNombreCliente(rs.getString("nombre_cliente"));
        dto.setNombreServicio(rs.getString("nombre_servicio"));
        dto.setTituloProyecto(rs.getString("titulo_proyecto"));
        dto.setUbicacion(rs.getString("ubicacion"));
        dto.setEstadoCotizacion(EnumMapper.fromString(EstadoCotizacion.class, rs.getString("estado_cotizacion")));
        dto.setPrecioCotizado(rs.getBigDecimal("precio_cotizado"));
        dto.setObservacionesAdmin(rs.getString("observaciones_admin"));
        dto.setFechaSolicitud(rs.getTimestamp("fecha_solicitud"));
        return dto;
    }
}
