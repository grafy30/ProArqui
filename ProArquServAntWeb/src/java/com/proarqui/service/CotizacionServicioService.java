package com.proarqui.service;

import com.proarqui.entity.CotizacionServicio;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public interface CotizacionServicioService {

    boolean guardar(CotizacionServicio cotizacion);

    Optional<CotizacionServicio> buscarPorId(Integer idCotizacion);

    List<CotizacionServicio> listarPorCliente(Integer idCliente);

    List<CotizacionServicio> listarTodas();
    
    boolean responderCotizacion(CotizacionServicio cotizacion);
    
    boolean responderYGenerarContratacion(CotizacionServicio cotizacion);
}
