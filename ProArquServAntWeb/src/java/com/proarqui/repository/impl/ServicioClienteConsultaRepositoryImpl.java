package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.dto.ServicioClienteVistaDTO;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.repository.ServicioClienteConsultaRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Wilson
 */
public class ServicioClienteConsultaRepositoryImpl implements ServicioClienteConsultaRepository {

    private static final String FIND_VISTA_ALL_SQL
            = "SELECT sc.id_servicio_cliente, sc.id_cliente, sc.id_servicio, sc.id_personal_asignado, "
            + "pc.nombres AS nombre_cliente, s.nombre AS nombre_servicio, p.nombres AS nombre_personal, "
            + "sc.fecha_inicio, sc.fecha_fin, sc.estado, sc.precio_final, sc.detalles, sc.fecha_contratacion, "
            + "MAX(pg.estado) AS estado_pago, COUNT(pg.id_pago) AS total_pagos "
            + "FROM servicios_cliente sc "
            + "INNER JOIN perfiles pc ON sc.id_cliente = pc.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "LEFT JOIN personal p ON sc.id_personal_asignado = p.id_personal "
            + "LEFT JOIN pagos pg ON sc.id_servicio_cliente = pg.id_servicio_cliente "
            + "GROUP BY sc.id_servicio_cliente, sc.id_cliente, sc.id_servicio, sc.id_personal_asignado, "
            + "pc.nombres, s.nombre, p.nombres, sc.fecha_inicio, sc.fecha_fin, sc.estado, sc.precio_final, sc.detalles, sc.fecha_contratacion "
            + "ORDER BY sc.fecha_contratacion DESC";

    private static final String FIND_VISTA_BY_CLIENTE_SQL
            = "SELECT sc.id_servicio_cliente, sc.id_cliente, sc.id_servicio, sc.id_personal_asignado, "
            + "pc.nombres AS nombre_cliente, s.nombre AS nombre_servicio, p.nombres AS nombre_personal, "
            + "sc.fecha_inicio, sc.fecha_fin, sc.estado, sc.precio_final, sc.detalles, sc.fecha_contratacion, "
            + "MAX(pg.estado) AS estado_pago, COUNT(pg.id_pago) AS total_pagos "
            + "FROM servicios_cliente sc "
            + "INNER JOIN perfiles pc ON sc.id_cliente = pc.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "LEFT JOIN personal p ON sc.id_personal_asignado = p.id_personal "
            + "LEFT JOIN pagos pg ON sc.id_servicio_cliente = pg.id_servicio_cliente "
            + "WHERE sc.id_cliente = ? "
            + "GROUP BY sc.id_servicio_cliente, sc.id_cliente, sc.id_servicio, sc.id_personal_asignado, "
            + "pc.nombres, s.nombre, p.nombres, sc.fecha_inicio, sc.fecha_fin, sc.estado, sc.precio_final, sc.detalles, sc.fecha_contratacion "
            + "ORDER BY sc.fecha_contratacion DESC";

    @Override
    public List<ServicioClienteVistaDTO> findVistaAll() throws SQLException {
        List<ServicioClienteVistaDTO> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_VISTA_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public List<ServicioClienteVistaDTO> findVistaByCliente(Integer idCliente) throws SQLException {
        List<ServicioClienteVistaDTO> lista = new ArrayList<>();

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

    private ServicioClienteVistaDTO mapRow(ResultSet rs) throws SQLException {
        ServicioClienteVistaDTO dto = new ServicioClienteVistaDTO();

        dto.setIdServicioCliente(rs.getInt("id_servicio_cliente"));
        dto.setIdCliente(rs.getInt("id_cliente"));
        dto.setIdServicio(rs.getInt("id_servicio"));
        dto.setIdPersonalAsignado((Integer) rs.getObject("id_personal_asignado"));
        dto.setNombreCliente(rs.getString("nombre_cliente"));
        dto.setNombreServicio(rs.getString("nombre_servicio"));
        dto.setNombrePersonal(rs.getString("nombre_personal"));
        dto.setFechaInicio(rs.getDate("fecha_inicio"));
        dto.setFechaFin(rs.getDate("fecha_fin"));
        dto.setEstado(EnumMapper.fromString(EstadoServicioCliente.class, rs.getString("estado")));
        dto.setPrecioFinal(rs.getBigDecimal("precio_final"));
        dto.setDetalles(rs.getString("detalles"));
        dto.setFechaContratacion(rs.getTimestamp("fecha_contratacion"));
        dto.setEstadoPago(rs.getString("estado_pago"));
        dto.setTienePago(rs.getInt("total_pagos") > 0);

        return dto;
    }
}
