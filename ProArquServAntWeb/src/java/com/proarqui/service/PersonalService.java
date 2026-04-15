package com.proarqui.service;

import com.proarqui.entity.Personal;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface PersonalService {

    List<Personal> listarTodos();

    List<Personal> listarActivos();

    Optional<Personal> buscarPorId(Integer idPersonal);

    boolean guardar(Personal personal);

    boolean actualizar(Personal personal);

    boolean eliminar(Integer idPersonal);
}
