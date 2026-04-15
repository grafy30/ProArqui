package com.proarqui.repository;
import com.proarqui.entity.Cliente;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
/**
 * @author Wilson
 */
public interface ClienteRepository {

    boolean save(Cliente cliente) throws SQLException;

    boolean save(Cliente cliente, Connection connection) throws SQLException;

    List<Cliente> findAll() throws SQLException;
    
    Optional<Cliente> findByIdUsuario(Integer idUsuario) throws SQLException;

    boolean update(Cliente cliente) throws SQLException;
    
}
