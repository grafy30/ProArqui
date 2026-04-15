package com.proarqui.service.impl;

import com.proarqui.dto.PagoVistaDTO;
import com.proarqui.repository.PagoConsultaRepository;
import com.proarqui.repository.impl.PagoConsultaRepositoryImpl;
import com.proarqui.service.PagoConsultaService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class PagoConsultaServiceImpl implements PagoConsultaService {

    private final PagoConsultaRepository pagoConsultaRepository;

    public PagoConsultaServiceImpl() {
        this.pagoConsultaRepository = new PagoConsultaRepositoryImpl();
    }

    @Override
    public List<PagoVistaDTO> listarVistaTodos() {
        try {
            return pagoConsultaRepository.findVistaAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<PagoVistaDTO> listarVistaPorCliente(Integer idCliente) {
        try {
            return pagoConsultaRepository.findVistaByCliente(idCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
