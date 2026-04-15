package com.proarqui.service;

import com.proarqui.entity.Cliente;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface ClienteService {

    List<Cliente> listarTodos();

    Optional<Cliente> buscarPorIdUsuario(Integer idUsuario);
}
