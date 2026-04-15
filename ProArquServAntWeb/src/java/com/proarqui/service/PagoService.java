package com.proarqui.service;

import com.proarqui.entity.Pago;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface PagoService {

    boolean guardar(Pago pago);

    Optional<Pago> buscarPorId(Integer idPago);

    List<Pago> listarPorServicioCliente(Integer idServicioCliente);

    List<Pago> listarTodos();

    boolean actualizarEstado(Pago pago);
    
    boolean existePagoActivoPorServicioCliente(Integer idServicioCliente);
}
