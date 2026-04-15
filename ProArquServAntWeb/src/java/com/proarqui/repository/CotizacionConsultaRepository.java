package com.proarqui.repository;

import com.proarqui.dto.CotizacionVistaDTO;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Wilson
 */
public interface CotizacionConsultaRepository {

    List<CotizacionVistaDTO> findVistaByCliente(Integer idCliente) throws SQLException;

    List<CotizacionVistaDTO> findVistaAll() throws SQLException;
}
