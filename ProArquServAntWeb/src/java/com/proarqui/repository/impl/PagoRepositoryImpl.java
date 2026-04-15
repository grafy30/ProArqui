package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.Pago;
import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.MetodoPago;
import com.proarqui.repository.PagoRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class PagoRepositoryImpl implements PagoRepository {

    private static final String INSERT_SQL
            = "INSERT INTO pagos (id_servicio_cliente, monto, metodo, estado, comprobante_url, observaciones) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String FIND_BY_ID_SQL
            = "SELECT * FROM pagos WHERE id_pago = ?";

    private static final String FIND_BY_SERVICIO_CLIENTE_SQL
            = "SELECT * FROM pagos WHERE id_servicio_cliente = ? ORDER BY fecha_pago DESC";

    private static final String FIND_ALL_SQL
            = "SELECT * FROM pagos ORDER BY fecha_pago DESC";

    private static final String UPDATE_ESTADO_SQL
            = "UPDATE pagos SET estado = ?, observaciones = ? WHERE id_pago = ?";

    private static final String EXISTS_PAGO_ACTIVO_SQL
            = "SELECT 1 FROM pagos WHERE id_servicio_cliente = ? AND estado IN ('Pendiente', 'Completado') LIMIT 1";

    @Override
    public boolean save(Pago pago) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, pago.getIdServicioCliente());
            ps.setBigDecimal(2, pago.getMonto());
            ps.setString(3, EnumMapper.toString(pago.getMetodo()));
            ps.setString(4, EnumMapper.toString(pago.getEstado()));
            ps.setString(5, pago.getComprobanteUrl());
            ps.setString(6, pago.getObservaciones());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Pago> findById(Integer idPago) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idPago);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Pago> findByServicioCliente(Integer idServicioCliente) throws SQLException {
        List<Pago> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_BY_SERVICIO_CLIENTE_SQL)) {

            ps.setInt(1, idServicioCliente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRow(rs));
                }
            }
        }

        return lista;
    }

    @Override
    public List<Pago> findAll() throws SQLException {
        List<Pago> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(FIND_ALL_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }

        return lista;
    }

    @Override
    public boolean updateEstado(Pago pago) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_ESTADO_SQL)) {

            ps.setString(1, EnumMapper.toString(pago.getEstado()));
            ps.setString(2, pago.getObservaciones());
            ps.setInt(3, pago.getIdPago());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean existsPagoActivoByServicioCliente(Integer idServicioCliente) throws SQLException {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(EXISTS_PAGO_ACTIVO_SQL)) {

            ps.setInt(1, idServicioCliente);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private Pago mapRow(ResultSet rs) throws SQLException {
        Pago pago = new Pago();
        pago.setIdPago(rs.getInt("id_pago"));
        pago.setIdServicioCliente(rs.getInt("id_servicio_cliente"));
        pago.setMonto(rs.getBigDecimal("monto"));
        pago.setFechaPago(rs.getTimestamp("fecha_pago"));
        pago.setMetodo(EnumMapper.fromString(MetodoPago.class, rs.getString("metodo")));
        pago.setEstado(EnumMapper.fromString(EstadoPago.class, rs.getString("estado")));
        pago.setComprobanteUrl(rs.getString("comprobante_url"));
        pago.setObservaciones(rs.getString("observaciones"));
        return pago;
    }
}
