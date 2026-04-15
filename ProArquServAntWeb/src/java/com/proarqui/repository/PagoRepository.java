package com.proarqui.repository;

import com.proarqui.entity.Pago;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface PagoRepository {

    boolean save(Pago pago) throws SQLException;

    Optional<Pago> findById(Integer idPago) throws SQLException;

    List<Pago> findByServicioCliente(Integer idServicioCliente) throws SQLException;

    List<Pago> findAll() throws SQLException;

    boolean updateEstado(Pago pago) throws SQLException;
    
    boolean existsPagoActivoByServicioCliente(Integer idServicioCliente) throws SQLException;
}
