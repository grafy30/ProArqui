package com.proarqui.service.impl;

import com.proarqui.entity.Pago;
import com.proarqui.repository.PagoRepository;
import com.proarqui.repository.impl.PagoRepositoryImpl;
import com.proarqui.service.PagoService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;

    public PagoServiceImpl() {
        this.pagoRepository = new PagoRepositoryImpl();
    }

    @Override
    public boolean guardar(Pago pago) {
        try {
            if (!validar(pago)) {
                return false;
            }
            return pagoRepository.save(pago);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Optional<Pago> buscarPorId(Integer idPago) {
        try {
            return pagoRepository.findById(idPago);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<Pago> listarPorServicioCliente(Integer idServicioCliente) {
        try {
            return pagoRepository.findByServicioCliente(idServicioCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<Pago> listarTodos() {
        try {
            return pagoRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean actualizarEstado(Pago pago) {
        try {
            if (pago == null || pago.getIdPago() == null || pago.getEstado() == null) {
                return false;
            }
            return pagoRepository.updateEstado(pago);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean existePagoActivoPorServicioCliente(Integer idServicioCliente) {
        try {
            if (idServicioCliente == null) {
                return false;
            }
            return pagoRepository.existsPagoActivoByServicioCliente(idServicioCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean validar(Pago pago) {
        if (pago == null) {
            return false;
        }
        if (pago.getIdServicioCliente() == null) {
            return false;
        }
        if (pago.getMonto() == null) {
            return false;
        }
        if (pago.getMonto().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (pago.getMetodo() == null) {
            return false;
        }
        if (pago.getEstado() == null) {
            return false;
        }
        return true;
    }
}
