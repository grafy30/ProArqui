package com.proarqui.repository;
import com.proarqui.entity.Perfil;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
/**
 * @author Wilson
 */
public interface PerfilRepository {

    boolean save(Perfil perfil) throws SQLException;

    boolean save(Perfil perfil, Connection connection) throws SQLException;

    Optional<Perfil> findByIdUsuario(Integer idUsuario) throws SQLException;

    boolean update(Perfil perfil) throws SQLException;
}
