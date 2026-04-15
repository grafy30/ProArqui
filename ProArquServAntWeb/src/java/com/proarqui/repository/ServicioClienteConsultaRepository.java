package com.proarqui.repository;

import com.proarqui.dto.ServicioClienteVistaDTO;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Wilson
 */
public interface ServicioClienteConsultaRepository {

    List<ServicioClienteVistaDTO> findVistaAll() throws SQLException;

    List<ServicioClienteVistaDTO> findVistaByCliente(Integer idCliente) throws SQLException;
}
