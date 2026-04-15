package com.proarqui.repository;

import com.proarqui.entity.CotizacionServicio;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface CotizacionServicioRepository {

    boolean save(CotizacionServicio cotizacion) throws SQLException;

    Optional<CotizacionServicio> findById(Integer idCotizacion) throws SQLException;

    List<CotizacionServicio> findByCliente(Integer idCliente) throws SQLException;

    List<CotizacionServicio> findAll() throws SQLException;

    boolean updateRespuestaAdmin(CotizacionServicio cotizacion) throws SQLException;
    
    boolean updateRespuestaAdmin(Connection conn, CotizacionServicio cotizacion) throws SQLException;

}
