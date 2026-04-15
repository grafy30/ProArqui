package com.proarqui.service.impl;
import com.proarqui.config.DBConnection;
import com.proarqui.dto.AuthResult;
import com.proarqui.dto.LoginRequest;
import com.proarqui.dto.RegisterRequest;
import com.proarqui.entity.Cliente;
import com.proarqui.entity.Perfil;
import com.proarqui.entity.Usuario;
import com.proarqui.enums.RolUsuario;
import com.proarqui.enums.TipoCliente;
import com.proarqui.repository.ClienteRepository;
import com.proarqui.repository.PerfilRepository;
import com.proarqui.repository.UsuarioRepository;
import com.proarqui.repository.impl.ClienteRepositoryImpl;
import com.proarqui.repository.impl.PerfilRepositoryImpl;
import com.proarqui.repository.impl.UsuarioRepositoryImpl;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import org.mindrot.jbcrypt.BCrypt;
import com.proarqui.service.AuthService;
/**
 * @author Wilson
 */
public class AuthServiceImpl implements AuthService{

    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final ClienteRepository clienteRepository;

    public AuthServiceImpl() {
        this.usuarioRepository = new UsuarioRepositoryImpl();
        this.perfilRepository = new PerfilRepositoryImpl();
        this.clienteRepository = new ClienteRepositoryImpl();
    }

    public AuthServiceImpl(UsuarioRepository usuarioRepository,
                           PerfilRepository perfilRepository,
                           ClienteRepository clienteRepository) {
        this.usuarioRepository = usuarioRepository;
        this.perfilRepository = perfilRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public AuthResult register(RegisterRequest request) {
        try {
            String validationMessage = validateRegisterRequest(request);
            if (validationMessage != null) {
                return new AuthResult(false, validationMessage);
            }

            if (usuarioRepository.existsByEmail(request.getEmail().trim())) {
                return new AuthResult(false, "El correo ya está registrado.");
            }

            try (Connection connection = DBConnection.getConnection()) {
                connection.setAutoCommit(false);

                try {
                    Usuario usuario = buildUsuario(request);
                    Integer idUsuario = usuarioRepository.save(usuario, connection);

                    Perfil perfil = buildPerfil(idUsuario, request);
                    boolean perfilSaved = perfilRepository.save(perfil, connection);

                    if (!perfilSaved) {
                        throw new SQLException("No se pudo guardar el perfil.");
                    }

                    Cliente cliente = buildCliente(idUsuario, request);
                    boolean clienteSaved = clienteRepository.save(cliente, connection);

                    if (!clienteSaved) {
                        throw new SQLException("No se pudo guardar el cliente.");
                    }

                    connection.commit();

                    usuario.setIdUsuario(idUsuario);
                    cliente.setIdUsuario(idUsuario);
                    perfil.setIdUsuario(idUsuario);

                    return new AuthResult(true, "Cuenta creada correctamente.", usuario, perfil, cliente);

                } catch (Exception e) {
                    connection.rollback();
                    return new AuthResult(false, "Error al registrar la cuenta: " + e.getMessage());
                } finally {
                    connection.setAutoCommit(true);
                }
            }

        } catch (SQLException e) {
            return new AuthResult(false, "Error de base de datos: " + e.getMessage());
        }
    }

    @Override
    public AuthResult login(LoginRequest request) {
        try {
            String validationMessage = validateLoginRequest(request);
            if (validationMessage != null) {
                return new AuthResult(false, validationMessage);
            }

            Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(request.getEmail().trim());

            if (!usuarioOpt.isPresent()) {
                return new AuthResult(false, "Correo o contraseña incorrectos.");
            }

            Usuario usuario = usuarioOpt.get();

            if (!Boolean.TRUE.equals(usuario.getIsActive())) {
                return new AuthResult(false, "Tu cuenta está desactivada.");
            }

            String passwordHash = usuario.getPasswordHash();

            if (passwordHash == null || passwordHash.trim().isEmpty()) {
                return new AuthResult(false, "La cuenta no tiene contraseña local configurada.");
            }

            boolean passwordOk = BCrypt.checkpw(request.getPassword(), passwordHash);

            if (!passwordOk) {
                return new AuthResult(false, "Correo o contraseña incorrectos.");
            }

            usuarioRepository.updateLastLogin(usuario.getIdUsuario());

            Optional<Perfil> perfilOpt = perfilRepository.findByIdUsuario(usuario.getIdUsuario());
            Optional<Cliente> clienteOpt = clienteRepository.findByIdUsuario(usuario.getIdUsuario());

            Perfil perfil = perfilOpt.orElse(null);
            Cliente cliente = clienteOpt.orElse(null);

            return new AuthResult(true, "Login correcto.", usuario, perfil, cliente);

        } catch (SQLException e) {
            return new AuthResult(false, "Error de base de datos: " + e.getMessage());
        }
    }

    private String validateRegisterRequest(RegisterRequest request) {
        if (request == null) {
            return "La solicitud de registro es inválida.";
        }

        if (isBlank(request.getEmail())) {
            return "El correo es obligatorio.";
        }

        if (isBlank(request.getPassword())) {
            return "La contraseña es obligatoria.";
        }

        if (isBlank(request.getConfirmPassword())) {
            return "La confirmación de contraseña es obligatoria.";
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return "Las contraseñas no coinciden.";
        }

        if (request.getPassword().length() < 8) {
            return "La contraseña debe tener al menos 8 caracteres.";
        }

        if (isBlank(request.getNombres())) {
            return "Los nombres son obligatorios.";
        }

        return null;
    }

    private String validateLoginRequest(LoginRequest request) {
        if (request == null) {
            return "La solicitud de login es inválida.";
        }

        if (isBlank(request.getEmail())) {
            return "El correo es obligatorio.";
        }

        if (isBlank(request.getPassword())) {
            return "La contraseña es obligatoria.";
        }

        return null;
    }

    private Usuario buildUsuario(RegisterRequest request) {
        Usuario usuario = new Usuario();
        usuario.setEmail(request.getEmail().trim());
        usuario.setPasswordHash(hashPassword(request.getPassword()));
        usuario.setGoogleId(null);
        usuario.setRol(RolUsuario.USER);
        usuario.setEmailVerificado(false);
        usuario.setIsActive(true);
        usuario.setLastLogin((Timestamp) null);
        return usuario;
    }

    private Perfil buildPerfil(Integer idUsuario, RegisterRequest request) {
        Perfil perfil = new Perfil();
        perfil.setIdUsuario(idUsuario);
        perfil.setNombres(request.getNombres().trim());
        perfil.setNickname(normalizeNullable(request.getNickname()));
        perfil.setFotoUrl(null);
        return perfil;
    }

    private Cliente buildCliente(Integer idUsuario, RegisterRequest request) {
        Cliente cliente = new Cliente();
        cliente.setIdUsuario(idUsuario);
        cliente.setTelefono(normalizeNullable(request.getTelefono()));
        cliente.setDireccion(normalizeNullable(request.getDireccion()));
        cliente.setEmpresa(normalizeNullable(request.getEmpresa()));
        cliente.setTipoCliente(TipoCliente.Nuevo);
        return cliente;
    }

    private String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String normalizeNullable(String value) {
        return isBlank(value) ? null : value.trim();
    }
}