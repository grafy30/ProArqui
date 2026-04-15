package com.proarqui.service;

import com.proarqui.dto.ClienteNombreDTO;
import java.util.List;

/**
 * @author Wilson
 */

public interface ClienteRepositoryBridgeService {

    List<ClienteNombreDTO> listarClientesConNombre();
}
