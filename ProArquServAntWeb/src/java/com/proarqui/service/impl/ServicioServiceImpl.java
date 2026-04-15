package com.proarqui.service.impl;

import com.proarqui.entity.Servicio;
import com.proarqui.repository.ServicioRepository;
import com.proarqui.repository.impl.ServicioRepositoryImpl;
import com.proarqui.service.ServicioService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioServiceImpl() {
        this.servicioRepository = new ServicioRepositoryImpl();
    }

    public ServicioServiceImpl(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @Override
    public List<Servicio> listarTodos() {
        try {
            return servicioRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<Servicio> listarActivos() {
        try {
            return servicioRepository.findAllActive();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Optional<Servicio> buscarPorId(Integer idServicio) {
        try {
            return servicioRepository.findById(idServicio);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public boolean guardar(Servicio servicio) {
        try {
            if (!validar(servicio)) {
                return false;
            }
            return servicioRepository.save(servicio);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(Servicio servicio) {
        try {
            if (servicio == null || servicio.getIdServicio() == null || !validar(servicio)) {
                return false;
            }
            return servicioRepository.update(servicio);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer idServicio) {
        try {
            if (idServicio == null) {
                return false;
            }
            return servicioRepository.deleteById(idServicio);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean validar(Servicio servicio) {
        if (servicio == null) {
            return false;
        }
        if (servicio.getIdCategoria() == null) {
            return false;
        }
        if (servicio.getNombre() == null || servicio.getNombre().trim().isEmpty()) {
            return false;
        }
        if (servicio.getPrecioBase() == null) {
            return false;
        }
        return true;
    }
}
