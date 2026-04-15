package com.proarqui.repository;
import com.proarqui.entity.Usuario;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
/**
 * @author Wilson
 */
public interface UsuarioRepository {

    Integer save(Usuario usuario) throws SQLException;

    Integer save(Usuario usuario, Connection connection) throws SQLException;

    Optional<Usuario> findById(Integer idUsuario) throws SQLException;

    Optional<Usuario> findByEmail(String email) throws SQLException;

    boolean existsByEmail(String email) throws SQLException;

    boolean updateLastLogin(Integer idUsuario) throws SQLException;

    boolean updateIsActive(Integer idUsuario, boolean isActive) throws SQLException;
    
    boolean updateGoogleId(Integer idUsuario, String googleId, boolean emailVerificado) throws SQLException;
}