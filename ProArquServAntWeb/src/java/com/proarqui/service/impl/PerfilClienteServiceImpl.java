package com.proarqui.service.impl;

import com.proarqui.entity.Cliente;
import com.proarqui.entity.Perfil;
import com.proarqui.repository.ClienteRepository;
import com.proarqui.repository.PerfilRepository;
import com.proarqui.repository.impl.ClienteRepositoryImpl;
import com.proarqui.repository.impl.PerfilRepositoryImpl;
import com.proarqui.service.PerfilClienteService;

import java.sql.SQLException;
import java.util.Optional;

/**
 * @author Wilson
 */
public class PerfilClienteServiceImpl implements PerfilClienteService {

    private final PerfilRepository perfilRepository;
    private final ClienteRepository clienteRepository;

    public PerfilClienteServiceImpl() {
        this.perfilRepository = new PerfilRepositoryImpl();
        this.clienteRepository = new ClienteRepositoryImpl();
    }

    public PerfilClienteServiceImpl(PerfilRepository perfilRepository, ClienteRepository clienteRepository) {
        this.perfilRepository = perfilRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Perfil obtenerPerfil(Integer idUsuario) {
        try {
            Optional<Perfil> perfilOpt = perfilRepository.findByIdUsuario(idUsuario);
            return perfilOpt.orElse(null);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Cliente obtenerCliente(Integer idUsuario) {
        try {
            Optional<Cliente> clienteOpt = clienteRepository.findByIdUsuario(idUsuario);
            return clienteOpt.orElse(null);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean actualizarPerfilYCliente(Perfil perfil, Cliente cliente) {
        try {
            if (perfil == null || perfil.getIdUsuario() == null) {
                return false;
            }

            boolean perfilOk = perfilRepository.update(perfil);

            if (!perfilOk) {
                return false;
            }

            if (cliente != null) {
                return clienteRepository.update(cliente);
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
