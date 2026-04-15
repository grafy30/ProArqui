package com.proarqui.service;
import com.proarqui.entity.CategoriaServicio;
import java.util.List;
import java.util.Optional;
/**
 * @author Wilson
 */
public interface CategoriaServicioService {

    List<CategoriaServicio> listarTodas();

    List<CategoriaServicio> listarActivas();

    Optional<CategoriaServicio> buscarPorId(Integer idCategoria);

    boolean guardar(CategoriaServicio categoria);

    boolean actualizar(CategoriaServicio categoria);

    boolean eliminar(Integer idCategoria);
}
