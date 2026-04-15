package com.proarqui.repository;

import com.proarqui.entity.ServicioCliente;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface ServicioClienteRepository {

    List<ServicioCliente> findAll() throws SQLException;

    List<ServicioCliente> findByCliente(Integer idCliente) throws SQLException;

    Optional<ServicioCliente> findById(Integer idServicioCliente) throws SQLException;

    boolean save(ServicioCliente servicioCliente) throws SQLException;

    boolean update(ServicioCliente servicioCliente) throws SQLException;

    boolean deleteById(Integer idServicioCliente) throws SQLException;
    
    boolean existsByIdCotizacion(Integer idCotizacion) throws SQLException;
    
    boolean updateEstado(Integer idServicioCliente, com.proarqui.enums.EstadoServicioCliente estado) throws SQLException;
}
