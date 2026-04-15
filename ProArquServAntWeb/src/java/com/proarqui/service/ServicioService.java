package com.proarqui.service;

import com.proarqui.entity.Servicio;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface ServicioService {

    List<Servicio> listarTodos();

    List<Servicio> listarActivos();

    Optional<Servicio> buscarPorId(Integer idServicio);

    boolean guardar(Servicio servicio);

    boolean actualizar(Servicio servicio);

    boolean eliminar(Integer idServicio);
}
