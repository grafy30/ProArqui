package com.proarqui.service;

import com.proarqui.entity.ServicioCliente;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */

public interface ServicioClienteService {

    List<ServicioCliente> listarTodos();

    List<ServicioCliente> listarPorCliente(Integer idCliente);

    Optional<ServicioCliente> buscarPorId(Integer idServicioCliente);

    boolean guardar(ServicioCliente servicioCliente);

    boolean actualizar(ServicioCliente servicioCliente);

    boolean eliminar(Integer idServicioCliente);
    
    boolean actualizarEstado(Integer idServicioCliente, com.proarqui.enums.EstadoServicioCliente estado);
}
