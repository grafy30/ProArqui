package com.proarqui.repository.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.Usuario;
import com.proarqui.enums.RolUsuario;
import com.proarqui.repository.UsuarioRepository;
import com.proarqui.util.EnumMapper;

import java.sql.*;
import java.util.Optional;

/**
 *
 * @author Wilson
 */
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private static final String INSERT_SQL
            = "INSERT INTO usuarios (email, password_hash, google_id, rol, email_verificado, is_active, last_login) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String FIND_BY_ID_SQL
            = "SELECT id_usuario, email, password_hash, google_id, rol, email_verificado, is_active, last_login, created_at, updated_at "
            + "FROM usuarios WHERE id_usuario = ?";

    private static final String FIND_BY_EMAIL_SQL
            = "SELECT id_usuario, email, password_hash, google_id, rol, email_verificado, is_active, last_login, created_at, updated_at "
            + "FROM usuarios WHERE email = ?";

    private static final String EXISTS_BY_EMAIL_SQL
            = "SELECT 1 FROM usuarios WHERE email = ?";

    private static final String UPDATE_LAST_LOGIN_SQL
            = "UPDATE usuarios SET last_login = CURRENT_TIMESTAMP WHERE id_usuario = ?";

    private static final String UPDATE_IS_ACTIVE_SQL
            = "UPDATE usuarios SET is_active = ? WHERE id_usuario = ?";

    private static final String UPDATE_GOOGLE_ID_SQL
            = "UPDATE usuarios SET google_id = ?, email_verificado = ? WHERE id_usuario = ?";

    @Override
    public Integer save(Usuario usuario) throws SQLException {
        try (Connection connection = DBConnection.getConnection()) {
            return save(usuario, connection);
        }
    }

    @Override
    public Integer save(Usuario usuario, Connection connection) throws SQLException {
        try (PreparedStatement ps = connection.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, usuario.getEmail());
            ps.setString(2, usuario.getPasswordHash());
            ps.setString(3, usuario.getGoogleId());
            ps.setString(4, EnumMapper.toString(usuario.getRol()));
            ps.setBoolean(5, Boolean.TRUE.equals(usuario.getEmailVerificado()));
            ps.setBoolean(6, Boolean.TRUE.equals(usuario.getIsActive()));

            if (usuario.getLastLogin() != null) {
                ps.setTimestamp(7, usuario.getLastLogin());
            } else {
                ps.setNull(7, Types.TIMESTAMP);
            }

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("No se pudo insertar el usuario.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            throw new SQLException("No se pudo obtener el id generado del usuario.");
        }
    }

    @Override
    public Optional<Usuario> findById(Integer idUsuario) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public Optional<Usuario> findByEmail(String email) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(FIND_BY_EMAIL_SQL)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean existsByEmail(String email) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(EXISTS_BY_EMAIL_SQL)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public boolean updateLastLogin(Integer idUsuario) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(UPDATE_LAST_LOGIN_SQL)) {

            ps.setInt(1, idUsuario);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateIsActive(Integer idUsuario, boolean isActive) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(UPDATE_IS_ACTIVE_SQL)) {

            ps.setBoolean(1, isActive);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateGoogleId(Integer idUsuario, String googleId, boolean emailVerificado) throws SQLException {
        try (Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(UPDATE_GOOGLE_ID_SQL)) {

            ps.setString(1, googleId);
            ps.setBoolean(2, emailVerificado);
            ps.setInt(3, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    private Usuario mapRow(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(rs.getInt("id_usuario"));
        usuario.setEmail(rs.getString("email"));
        usuario.setPasswordHash(rs.getString("password_hash"));
        usuario.setGoogleId(rs.getString("google_id"));
        usuario.setRol(EnumMapper.fromString(RolUsuario.class, rs.getString("rol")));
        usuario.setEmailVerificado(rs.getBoolean("email_verificado"));
        usuario.setIsActive(rs.getBoolean("is_active"));
        usuario.setLastLogin(rs.getTimestamp("last_login"));
        usuario.setCreatedAt(rs.getTimestamp("created_at"));
        usuario.setUpdatedAt(rs.getTimestamp("updated_at"));
        return usuario;
    }
}
