package com.proarqui.repository;
import com.proarqui.entity.CategoriaServicio;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
/**
 * @author Wilson
 */
public interface CategoriaServicioRepository {

    List<CategoriaServicio> findAll() throws SQLException;

    List<CategoriaServicio> findAllActive() throws SQLException;

    Optional<CategoriaServicio> findById(Integer idCategoria) throws SQLException;

    boolean save(CategoriaServicio categoria) throws SQLException;

    boolean update(CategoriaServicio categoria) throws SQLException;

    boolean deleteById(Integer idCategoria) throws SQLException;
}