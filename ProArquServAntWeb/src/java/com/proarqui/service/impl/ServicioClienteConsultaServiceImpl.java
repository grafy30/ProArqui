package com.proarqui.service.impl;

import com.proarqui.dto.ServicioClienteVistaDTO;
import com.proarqui.repository.ServicioClienteConsultaRepository;
import com.proarqui.repository.impl.ServicioClienteConsultaRepositoryImpl;
import com.proarqui.service.ServicioClienteConsultaService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class ServicioClienteConsultaServiceImpl implements ServicioClienteConsultaService {

    private final ServicioClienteConsultaRepository consultaRepository;

    public ServicioClienteConsultaServiceImpl() {
        this.consultaRepository = new ServicioClienteConsultaRepositoryImpl();
    }

    @Override
    public List<ServicioClienteVistaDTO> listarVistaTodos() {
        try {
            return consultaRepository.findVistaAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<ServicioClienteVistaDTO> listarVistaPorCliente(Integer idCliente) {
        try {
            return consultaRepository.findVistaByCliente(idCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
