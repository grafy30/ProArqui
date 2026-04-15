package com.proarqui.repository;

import com.proarqui.dto.PagoVistaDTO;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Wilson
 */
public interface PagoConsultaRepository {

    List<PagoVistaDTO> findVistaAll() throws SQLException;
    
    List<PagoVistaDTO> findVistaByCliente(Integer idCliente) throws SQLException;
}
