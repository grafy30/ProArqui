package com.proarqui.service.impl;

import com.proarqui.entity.ServicioCliente;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.repository.ServicioClienteRepository;
import com.proarqui.repository.impl.ServicioClienteRepositoryImpl;
import com.proarqui.service.ServicioClienteService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class ServicioClienteServiceImpl implements ServicioClienteService {

    private final ServicioClienteRepository servicioClienteRepository;

    public ServicioClienteServiceImpl() {
        this.servicioClienteRepository = new ServicioClienteRepositoryImpl();
    }

    @Override
    public List<ServicioCliente> listarTodos() {
        try {
            return servicioClienteRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<ServicioCliente> listarPorCliente(Integer idCliente) {
        try {
            return servicioClienteRepository.findByCliente(idCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Optional<ServicioCliente> buscarPorId(Integer idServicioCliente) {
        try {
            return servicioClienteRepository.findById(idServicioCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public boolean guardar(ServicioCliente servicioCliente) {
        try {
            if (!validar(servicioCliente)) {
                java.util.logging.Logger.getLogger(ServicioClienteServiceImpl.class.getName())
                        .info("VALIDACION FALLIDA EN ServicioClienteServiceImpl");

                java.util.logging.Logger.getLogger(ServicioClienteServiceImpl.class.getName())
                        .info("idCliente = " + servicioCliente.getIdCliente());

                java.util.logging.Logger.getLogger(ServicioClienteServiceImpl.class.getName())
                        .info("idServicio = " + servicioCliente.getIdServicio());

                java.util.logging.Logger.getLogger(ServicioClienteServiceImpl.class.getName())
                        .info("estado = " + servicioCliente.getEstado());
                return false;
            }
            return servicioClienteRepository.save(servicioCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(ServicioCliente servicioCliente) {
        try {
            if (servicioCliente == null || servicioCliente.getIdServicioCliente() == null || !validar(servicioCliente)) {
                return false;
            }
            return servicioClienteRepository.update(servicioCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer idServicioCliente) {
        try {
            if (idServicioCliente == null) {
                return false;
            }
            return servicioClienteRepository.deleteById(idServicioCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizarEstado(Integer idServicioCliente, EstadoServicioCliente estado) {
        try {
            if (idServicioCliente == null || estado == null) {
                return false;
            }
            return servicioClienteRepository.updateEstado(idServicioCliente, estado);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean validar(ServicioCliente sc) {
        if (sc == null) {
            return false;
        }
        if (sc.getIdCliente() == null) {
            return false;
        }
        if (sc.getIdServicio() == null) {
            return false;
        }
        if (sc.getEstado() == null) {
            return false;
        }

        if (sc.getPrecioFinal() == null || sc.getPrecioFinal().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (sc.getFechaInicio() != null && sc.getFechaFin() != null
                && sc.getFechaFin().before(sc.getFechaInicio())) {
            return false;
        }

        return true;
    }
}
