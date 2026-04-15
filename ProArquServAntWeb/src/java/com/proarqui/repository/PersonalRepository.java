package com.proarqui.repository;

import com.proarqui.entity.Personal;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface PersonalRepository {

    List<Personal> findAll() throws SQLException;

    List<Personal> findAllActive() throws SQLException;

    Optional<Personal> findById(Integer idPersonal) throws SQLException;

    boolean save(Personal personal) throws SQLException;

    boolean update(Personal personal) throws SQLException;

    boolean deleteById(Integer idPersonal) throws SQLException;
}
