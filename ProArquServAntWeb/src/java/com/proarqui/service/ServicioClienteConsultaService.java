package com.proarqui.service;

import com.proarqui.dto.ServicioClienteVistaDTO;
import java.util.List;

/**
 *
 * @author Wilson
 */
public interface ServicioClienteConsultaService {

    List<ServicioClienteVistaDTO> listarVistaTodos();

    List<ServicioClienteVistaDTO> listarVistaPorCliente(Integer idCliente);
}
