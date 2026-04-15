package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.dto.PagoVistaDTO;
import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.MetodoPago;
import com.proarqui.repository.PagoConsultaRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class PagoConsultaRepositoryImpl implements PagoConsultaRepository {

    private static final String FIND_VISTA_ALL_SQL
            = "SELECT p.id_pago, p.id_servicio_cliente, p.monto, p.fecha_pago, p.metodo, p.estado, "
            + "p.comprobante_url, p.observaciones, pf.nombres AS nombre_cliente, s.nombre AS nombre_servicio "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "INNER JOIN perfiles pf ON sc.id_cliente = pf.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "ORDER BY p.fecha_pago DESC";

    private static final String FIND_VISTA_BY_CLIENTE_SQL
            = "SELECT p.id_pago, p.id_servicio_cliente, p.monto, p.fecha_pago, p.metodo, p.estado, "
            + "p.comprobante_url, p.observaciones, pf.nombres AS nombre_cliente, s.nombre AS nombre_servicio "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "INNER JOIN perfiles pf ON sc.id_cliente = pf.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "WHERE sc.id_cliente = ? "
            + "ORDER BY p.fecha_pago DESC";

    @Override
    public List<PagoVistaDTO> findVistaAll() throws SQLException {
        List<PagoVistaDTO> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_VISTA_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PagoVistaDTO dto = new PagoVistaDTO();
                dto.setIdPago(rs.getInt("id_pago"));
                dto.setIdServicioCliente(rs.getInt("id_servicio_cliente"));
                dto.setNombreCliente(rs.getString("nombre_cliente"));
                dto.setNombreServicio(rs.getString("nombre_servicio"));
                dto.setMonto(rs.getBigDecimal("monto"));
                dto.setFechaPago(rs.getTimestamp("fecha_pago"));
                dto.setMetodo(EnumMapper.fromString(MetodoPago.class, rs.getString("metodo")));
                dto.setEstado(EnumMapper.fromString(EstadoPago.class, rs.getString("estado")));
                dto.setComprobanteUrl(rs.getString("comprobante_url"));
                dto.setObservaciones(rs.getString("observaciones"));
                lista.add(dto);
            }
        }

        return lista;
    }

    @Override
    public List<PagoVistaDTO> findVistaByCliente(Integer idCliente) throws SQLException {
        List<PagoVistaDTO> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_VISTA_BY_CLIENTE_SQL)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PagoVistaDTO dto = new PagoVistaDTO();
                    dto.setIdPago(rs.getInt("id_pago"));
                    dto.setIdServicioCliente(rs.getInt("id_servicio_cliente"));
                    dto.setNombreCliente(rs.getString("nombre_cliente"));
                    dto.setNombreServicio(rs.getString("nombre_servicio"));
                    dto.setMonto(rs.getBigDecimal("monto"));
                    dto.setFechaPago(rs.getTimestamp("fecha_pago"));
                    dto.setMetodo(EnumMapper.fromString(MetodoPago.class, rs.getString("metodo")));
                    dto.setEstado(EnumMapper.fromString(EstadoPago.class, rs.getString("estado")));
                    dto.setComprobanteUrl(rs.getString("comprobante_url"));
                    dto.setObservaciones(rs.getString("observaciones"));
                    lista.add(dto);
                }
            }
        }

        return lista;
    }
}
