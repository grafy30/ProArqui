package com.proarqui.service.impl;

import com.proarqui.entity.Cliente;
import com.proarqui.repository.ClienteRepository;
import com.proarqui.repository.impl.ClienteRepositoryImpl;
import com.proarqui.service.ClienteService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Wilson
 */
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl() {
        this.clienteRepository = new ClienteRepositoryImpl();
    }

    @Override
    public List<Cliente> listarTodos() {
        try {
            // si tu repo no tiene findAll, dime y te doy esa ampliación
            return clienteRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Optional<Cliente> buscarPorIdUsuario(Integer idUsuario) {
        try {
            return clienteRepository.findByIdUsuario(idUsuario);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
}
