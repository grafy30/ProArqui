package com.proarqui.service;

import com.proarqui.entity.Usuario;
import com.proarqui.enums.RolUsuario;
import com.proarqui.repository.UsuarioRepository;
import com.proarqui.repository.impl.UsuarioRepositoryImpl;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepositoryImpl();
    }

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario buscarPorEmail(String email) throws SQLException {
        validarEmail(email);
        Optional<Usuario> optional = usuarioRepository.findByEmail(email);
        return optional.orElse(null);
    }

    public Usuario loginOrRegisterWithGoogle(String googleId, String email) throws SQLException {
        validarEmail(email);

        if (googleId == null || googleId.trim().isEmpty()) {
            throw new IllegalArgumentException("El googleId es obligatorio.");
        }

        Optional<Usuario> optionalUsuario = usuarioRepository.findByEmail(email);
        Usuario usuario;

        if (optionalUsuario.isPresent()) {
            usuario = optionalUsuario.get();

            if (!Boolean.TRUE.equals(usuario.getIsActive())) {
                throw new IllegalStateException("La cuenta está inactiva.");
            }

            if (usuario.getGoogleId() == null || usuario.getGoogleId().trim().isEmpty()) {
                usuarioRepository.updateGoogleId(usuario.getIdUsuario(), googleId, true);
                usuario.setGoogleId(googleId);
                usuario.setEmailVerificado(true);
            }

            usuarioRepository.updateLastLogin(usuario.getIdUsuario());
            usuario.setLastLogin(new Timestamp(System.currentTimeMillis()));

            return usuario;
        }

        usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setPasswordHash(null);
        usuario.setGoogleId(googleId);

        // CAMBIA ESTA LÍNEA por el valor real de tu enum
        usuario.setRol(RolUsuario.USER);

        usuario.setEmailVerificado(true);
        usuario.setIsActive(true);
        usuario.setLastLogin(new Timestamp(System.currentTimeMillis()));

        Integer idGenerado = usuarioRepository.save(usuario);
        usuario.setIdUsuario(idGenerado);

        return usuario;
    }

    private void validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email es obligatorio.");
        }
    }
}
