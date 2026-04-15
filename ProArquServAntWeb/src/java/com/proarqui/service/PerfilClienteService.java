package com.proarqui.service;

import com.proarqui.entity.Cliente;
import com.proarqui.entity.Perfil;

/**
 * @author Wilson
 */
public interface PerfilClienteService {

    Perfil obtenerPerfil(Integer idUsuario);

    Cliente obtenerCliente(Integer idUsuario);

    boolean actualizarPerfilYCliente(Perfil perfil, Cliente cliente);
}
