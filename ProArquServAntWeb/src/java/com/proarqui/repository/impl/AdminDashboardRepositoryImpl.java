package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.dto.AdminDashboardDTO;
import com.proarqui.repository.AdminDashboardRepository;
import com.proarqui.dto.CotizacionVistaDTO;
import com.proarqui.dto.PagoVistaDTO;
import com.proarqui.dto.ServicioClienteVistaDTO;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.enums.MetodoPago;
import com.proarqui.util.EnumMapper;
import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Wilson
 */
public class AdminDashboardRepositoryImpl implements AdminDashboardRepository {

    private static final String TOTAL_COTIZACIONES_SQL
            = "SELECT COUNT(*) FROM cotizaciones_servicios";

    private static final String COTIZACIONES_PENDIENTES_SQL
            = "SELECT COUNT(*) FROM cotizaciones_servicios WHERE estado_cotizacion = 'Pendiente'";

    private static final String TOTAL_CONTRATACIONES_SQL
            = "SELECT COUNT(*) FROM servicios_cliente";

    private static final String CONTRATACIONES_ACTIVAS_SQL
            = "SELECT COUNT(*) FROM servicios_cliente WHERE estado IN ('Contratado', 'En_Proceso')";

    private static final String TOTAL_PAGOS_SQL
            = "SELECT COUNT(*) FROM pagos";

    private static final String PAGOS_COMPLETADOS_SQL
            = "SELECT COUNT(*) FROM pagos WHERE estado = 'Completado'";

    private static final String INGRESOS_TOTALES_SQL
            = "SELECT COALESCE(SUM(monto), 0) FROM pagos WHERE estado = 'Completado'";

    private static final String ULTIMAS_COTIZACIONES_SQL
            = "SELECT c.id_cotizacion, c.id_cliente, c.id_servicio, "
            + "p.nombres AS nombre_cliente, s.nombre AS nombre_servicio, "
            + "c.titulo_proyecto, c.ubicacion, c.estado_cotizacion, "
            + "c.precio_cotizado, c.observaciones_admin, c.fecha_solicitud "
            + "FROM cotizaciones_servicios c "
            + "INNER JOIN perfiles p ON c.id_cliente = p.id_usuario "
            + "INNER JOIN servicios s ON c.id_servicio = s.id_servicio "
            + "ORDER BY c.fecha_solicitud DESC LIMIT 5";

    private static final String ULTIMOS_PAGOS_SQL
            = "SELECT p.id_pago, p.id_servicio_cliente, p.monto, p.fecha_pago, p.metodo, p.estado, "
            + "p.comprobante_url, p.observaciones, pf.nombres AS nombre_cliente, s.nombre AS nombre_servicio "
            + "FROM pagos p "
            + "INNER JOIN servicios_cliente sc ON p.id_servicio_cliente = sc.id_servicio_cliente "
            + "INNER JOIN perfiles pf ON sc.id_cliente = pf.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "ORDER BY p.fecha_pago DESC LIMIT 5";

    private static final String ULTIMAS_CONTRATACIONES_SQL
            = "SELECT sc.id_servicio_cliente, sc.id_cliente, sc.id_servicio, sc.id_personal_asignado, "
            + "pc.nombres AS nombre_cliente, s.nombre AS nombre_servicio, p.nombres AS nombre_personal, "
            + "sc.fecha_inicio, sc.fecha_fin, sc.estado, sc.precio_final, sc.detalles, sc.fecha_contratacion "
            + "FROM servicios_cliente sc "
            + "INNER JOIN perfiles pc ON sc.id_cliente = pc.id_usuario "
            + "INNER JOIN servicios s ON sc.id_servicio = s.id_servicio "
            + "LEFT JOIN personal p ON sc.id_personal_asignado = p.id_personal "
            + "ORDER BY sc.fecha_contratacion DESC LIMIT 5";

    @Override
    public AdminDashboardDTO obtenerResumen() throws SQLException {
        AdminDashboardDTO dto = new AdminDashboardDTO();

        try (Connection conn = DBConnection.getConnection()) {
            dto.setTotalCotizaciones(obtenerConteo(conn, TOTAL_COTIZACIONES_SQL));
            dto.setCotizacionesPendientes(obtenerConteo(conn, COTIZACIONES_PENDIENTES_SQL));
            dto.setTotalContrataciones(obtenerConteo(conn, TOTAL_CONTRATACIONES_SQL));
            dto.setContratacionesActivas(obtenerConteo(conn, CONTRATACIONES_ACTIVAS_SQL));
            dto.setTotalPagos(obtenerConteo(conn, TOTAL_PAGOS_SQL));
            dto.setPagosCompletados(obtenerConteo(conn, PAGOS_COMPLETADOS_SQL));
            dto.setIngresosTotales(obtenerSuma(conn, INGRESOS_TOTALES_SQL));
            dto.setUltimasCotizaciones(obtenerUltimasCotizaciones(conn));
            dto.setUltimosPagos(obtenerUltimosPagos(conn));
            dto.setUltimasContrataciones(obtenerUltimasContrataciones(conn));
        }

        return dto;
    }

    private int obtenerConteo(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        }
    }

    private BigDecimal obtenerSuma(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                BigDecimal valor = rs.getBigDecimal(1);
                return valor != null ? valor : BigDecimal.ZERO;
            }
            return BigDecimal.ZERO;
        }
    }

    private List<CotizacionVistaDTO> obtenerUltimasCotizaciones(Connection conn) throws SQLException {
        List<CotizacionVistaDTO> lista = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ULTIMAS_COTIZACIONES_SQL); ResultSet rs = ps.executeQuery()) {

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

        return lista;
    }

    private List<PagoVistaDTO> obtenerUltimosPagos(Connection conn) throws SQLException {
        List<PagoVistaDTO> lista = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ULTIMOS_PAGOS_SQL); ResultSet rs = ps.executeQuery()) {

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

    private List<ServicioClienteVistaDTO> obtenerUltimasContrataciones(Connection conn) throws SQLException {
        List<ServicioClienteVistaDTO> lista = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ULTIMAS_CONTRATACIONES_SQL); ResultSet rs = ps.executeQuery()) {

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

        return lista;
    }
}
