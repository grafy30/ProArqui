package com.proarqui.service;

import com.proarqui.dto.CotizacionVistaDTO;
import java.util.List;

/**
 * @author Wilson
 */
public interface CotizacionConsultaService {

    List<CotizacionVistaDTO> listarVistaPorCliente(Integer idCliente);

    List<CotizacionVistaDTO> listarVistaTodas();
}
