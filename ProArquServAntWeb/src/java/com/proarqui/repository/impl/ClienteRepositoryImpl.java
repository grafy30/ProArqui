package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.Cliente;
import com.proarqui.enums.TipoCliente;
import com.proarqui.repository.ClienteRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class ClienteRepositoryImpl implements ClienteRepository {

    private static final String INSERT_SQL
            = "INSERT INTO clientes (id_usuario, telefono, direccion, empresa, tipo_cliente) VALUES (?, ?, ?, ?, ?)";

    private static final String FIND_ALL_SQL
            = "SELECT id_usuario, telefono, direccion, empresa, tipo_cliente, fecha_registro FROM clientes ORDER BY id_usuario DESC";

    private static final String FIND_ALL_WITH_NAME_SQL
            = "SELECT c.id_usuario, c.telefono, c.direccion, c.empresa, c.tipo_cliente, c.fecha_registro, "
            + "p.nombres "
            + "FROM clientes c "
            + "INNER JOIN perfiles p ON c.id_usuario = p.id_usuario "
            + "ORDER BY c.id_usuario DESC";

    private static final String FIND_BY_ID_USUARIO_SQL
            = "SELECT id_usuario, telefono, direccion, empresa, tipo_cliente, fecha_registro "
            + "FROM clientes WHERE id_usuario = ?";

    private static final String UPDATE_SQL
            = "UPDATE clientes SET telefono = ?, direccion = ?, empresa = ?, tipo_cliente = ? WHERE id_usuario = ?";

    @Override
    public boolean save(Cliente cliente) throws SQLException {
        try (Connection connection = DBConnection.getConnection()) {
            return save(cliente, connection);
        }
    }

    @Override
    public boolean save(Cliente cliente, Connection connection) throws SQLException {
        try (PreparedStatement ps = connection.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, cliente.getIdUsuario());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getEmpresa());
            ps.setString(5, EnumMapper.toString(cliente.getTipoCliente()));

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Cliente> findByIdUsuario(Integer idUsuario) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(FIND_BY_ID_USUARIO_SQL)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setIdUsuario(rs.getInt("id_usuario"));
                    cliente.setTelefono(rs.getString("telefono"));
                    cliente.setDireccion(rs.getString("direccion"));
                    cliente.setEmpresa(rs.getString("empresa"));
                    cliente.setTipoCliente(EnumMapper.fromString(TipoCliente.class, rs.getString("tipo_cliente")));
                    cliente.setFechaRegistro(rs.getTimestamp("fecha_registro"));
                    return Optional.of(cliente);
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean update(Cliente cliente) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, cliente.getTelefono());
            ps.setString(2, cliente.getDireccion());
            ps.setString(3, cliente.getEmpresa());
            ps.setString(4, EnumMapper.toString(cliente.getTipoCliente()));
            ps.setInt(5, cliente.getIdUsuario());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Cliente> findAll() throws SQLException {
        List<Cliente> lista = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(FIND_ALL_WITH_NAME_SQL); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setIdUsuario(rs.getInt("id_usuario"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
                cliente.setEmpresa(rs.getString("empresa"));
                cliente.setTipoCliente(
                        com.proarqui.util.EnumMapper.fromString(
                                com.proarqui.enums.TipoCliente.class,
                                rs.getString("tipo_cliente")
                        )
                );
                cliente.setFechaRegistro(rs.getTimestamp("fecha_registro"));

                // 🔥 IMPORTANTE (agrega este campo en Cliente si no existe)
                cliente.setNombre(rs.getString("nombres"));

                lista.add(cliente);
            }
        }

        return lista;
    }
}
