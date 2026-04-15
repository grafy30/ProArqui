package com.proarqui.repository;

import com.proarqui.entity.Servicio;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface ServicioRepository {

    List<Servicio> findAll() throws SQLException;

    List<Servicio> findAllActive() throws SQLException;

    Optional<Servicio> findById(Integer idServicio) throws SQLException;

    boolean save(Servicio servicio) throws SQLException;

    boolean update(Servicio servicio) throws SQLException;

    boolean deleteById(Integer idServicio) throws SQLException;
}
