package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.dto.CotizacionVistaDTO;
import com.proarqui.dto.PagoVistaDTO;
import com.proarqui.dto.ServicioClienteVistaDTO;
import com.proarqui.dto.UserDashboardDTO;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.enums.MetodoPago;
import com.proarqui.repository.UserDashboardRepository;
import com.proarqui.util.EnumMapper;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class UserDashboardRepositoryImpl implements UserDashboardRepository {

    private static final String DATOS_CLIENTE_SQL
            = "SELECT p.nombres, c.tipo_cliente "
            + "FROM perfiles p "
            + "INNER JOIN clientes c ON p.id_usuario = c.id_usuario "
            + "WHERE p.id_usuario = ?";

    private static final String TOTAL_COTIZACIONES_SQL
            = "SELECT COUNT(*) FROM cotizaciones_servicios WHERE id_cliente = ?";

    private static final String COTIZACIONES_PENDIENTES_SQL
            = "SELECT COUNT(*) FROM cotizaciones_servicios "
            + "WHERE id_cliente = ? AND estado_cotizacion = 'Pendiente'";

    private static final String TOTAL_SERVICIOS_SQL
            = "SELECT COUNT(*) FROM servicios_cliente WHERE id_cliente = ?";

    private static final String SERVICIOS_ACTIVOS_SQL
            = "SELECT COUNT(*) FROM servicios_cliente "
            + "WHERE id_cliente = ? AND estado IN ('Contratado', 'En_Proceso')";

    private static final String TOTAL_PAGOS_SQL
            = "SELECT COUNT(*) "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "WHERE sc.id_cliente = ?";

    private static final String PAGOS_PENDIENTES_SQL
            = "SELECT COUNT(*) "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "WHERE sc.id_cliente = ? AND p.estado = 'Pendiente'";

    private static final String TOTAL_PAGADO_SQL
            = "SELECT COALESCE(SUM(p.monto), 0) "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "WHERE sc.id_cliente = ? AND p.estado = 'Completado'";

    private static final String ULTIMAS_COTIZACIONES_SQL
            = "SELECT c.id_cotizacion, c.id_cliente, c.id_servicio, "
            + "pf.nombres AS nombre_cliente, s.nombre AS nombre_servicio, "
            + "c.titulo_proyecto, c.ubicacion, c.estado_cotizacion, "
            + "c.precio_cotizado, c.observaciones_admin, c.fecha_solicitud "
            + "FROM cotizaciones_servicios c "
            + "INNER JOIN perfiles pf ON c.id_cliente = pf.id_usuario "
            + "INNER JOIN servicios s ON c.id_servicio = s.id_servicio "
            + "WHERE c.id_cliente = ? "
            + "ORDER BY c.fecha_solicitud DESC LIMIT 5";

    private static final String ULTIMOS_PAGOS_SQL
            = "SELECT p.id_pago, p.id_servicio_cliente, p.monto, p.fecha_pago, p.metodo, p.estado, "
            + "p.comprobante_url, p.observaciones, pf.nombres AS nombre_cliente, s.nombre AS nombre_servicio "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "INNER JOIN perfiles pf ON sc.id_cliente = pf.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "WHERE sc.id_cliente = ? "
            + "ORDER BY p.fecha_pago DESC LIMIT 5";

    private static final String ULTIMOS_SERVICIOS_SQL
            = "SELECT sc.id_servicio_cliente, sc.id_cliente, sc.id_servicio, sc.id_personal_asignado, "
            + "pf.nombres AS nombre_cliente, s.nombre AS nombre_servicio, pe.nombres AS nombre_personal, "
            + "sc.fecha_inicio, sc.fecha_fin, sc.estado, sc.precio_final, sc.detalles, sc.fecha_contratacion "
            + "FROM servicios_cliente sc "
            + "INNER JOIN perfiles pf ON sc.id_cliente = pf.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "LEFT JOIN personal pe ON sc.id_personal_asignado = pe.id_personal "
            + "WHERE sc.id_cliente = ? "
            + "ORDER BY sc.fecha_contratacion DESC LIMIT 5";

    @Override
    public UserDashboardDTO obtenerResumen(int idUsuario) throws SQLException {
        UserDashboardDTO dto = new UserDashboardDTO();

        try (Connection conn = DBConnection.getConnection()) {
            cargarDatosCliente(conn, dto, idUsuario);

            dto.setTotalCotizaciones(obtenerConteo(conn, TOTAL_COTIZACIONES_SQL, idUsuario));
            dto.setCotizacionesPendientes(obtenerConteo(conn, COTIZACIONES_PENDIENTES_SQL, idUsuario));
            dto.setTotalServicios(obtenerConteo(conn, TOTAL_SERVICIOS_SQL, idUsuario));
            dto.setServiciosActivos(obtenerConteo(conn, SERVICIOS_ACTIVOS_SQL, idUsuario));
            dto.setTotalPagos(obtenerConteo(conn, TOTAL_PAGOS_SQL, idUsuario));
            dto.setPagosPendientes(obtenerConteo(conn, PAGOS_PENDIENTES_SQL, idUsuario));
            dto.setTotalPagado(obtenerSuma(conn, TOTAL_PAGADO_SQL, idUsuario));

            dto.setUltimasCotizaciones(obtenerUltimasCotizaciones(conn, idUsuario));
            dto.setUltimosPagos(obtenerUltimosPagos(conn, idUsuario));
            dto.setUltimosServicios(obtenerUltimosServicios(conn, idUsuario));
        }

        return dto;
    }

    private void cargarDatosCliente(Connection conn, UserDashboardDTO dto, int idUsuario) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(DATOS_CLIENTE_SQL)) {
            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dto.setNombreCliente(rs.getString("nombres"));
                    dto.setTipoCliente(rs.getString("tipo_cliente"));
                }
            }
        }
    }

    private int obtenerConteo(Connection conn, String sql, int idUsuario) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                return 0;
            }
        }
    }

    private BigDecimal obtenerSuma(Connection conn, String sql, int idUsuario) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BigDecimal valor = rs.getBigDecimal(1);
                    return valor != null ? valor : BigDecimal.ZERO;
                }
                return BigDecimal.ZERO;
            }
        }
    }

    private List<CotizacionVistaDTO> obtenerUltimasCotizaciones(Connection conn, int idUsuario) throws SQLException {
        List<CotizacionVistaDTO> lista = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ULTIMAS_COTIZACIONES_SQL)) {
            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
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
                    lista.add(dto);
                }
            }
        }

        return lista;
    }

    private List<PagoVistaDTO> obtenerUltimosPagos(Connection conn, int idUsuario) throws SQLException {
        List<PagoVistaDTO> lista = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ULTIMOS_PAGOS_SQL)) {
            ps.setInt(1, idUsuario);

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

    private List<ServicioClienteVistaDTO> obtenerUltimosServicios(Connection conn, int idUsuario) throws SQLException {
        List<ServicioClienteVistaDTO> lista = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ULTIMOS_SERVICIOS_SQL)) {
            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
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
                    lista.add(dto);
                }
            }
        }

        return lista;
    }
}
