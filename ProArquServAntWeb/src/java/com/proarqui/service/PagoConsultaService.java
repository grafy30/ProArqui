package com.proarqui.service;

import com.proarqui.dto.PagoVistaDTO;
import java.util.List;

/**
 * @author Wilson
 */
public interface PagoConsultaService {

    List<PagoVistaDTO> listarVistaTodos();
    
    List<PagoVistaDTO> listarVistaPorCliente(Integer idCliente);
}
