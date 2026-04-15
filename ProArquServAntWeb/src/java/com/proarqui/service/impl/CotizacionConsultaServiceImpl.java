package com.proarqui.service.impl;

import com.proarqui.dto.CotizacionVistaDTO;
import com.proarqui.repository.CotizacionConsultaRepository;
import com.proarqui.repository.impl.CotizacionConsultaRepositoryImpl;
import com.proarqui.service.CotizacionConsultaService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class CotizacionConsultaServiceImpl implements CotizacionConsultaService {

    private final CotizacionConsultaRepository consultaRepository;

    public CotizacionConsultaServiceImpl() {
        this.consultaRepository = new CotizacionConsultaRepositoryImpl();
    }

    @Override
    public List<CotizacionVistaDTO> listarVistaPorCliente(Integer idCliente) {
        try {
            return consultaRepository.findVistaByCliente(idCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<CotizacionVistaDTO> listarVistaTodas() {
        try {
            return consultaRepository.findVistaAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
