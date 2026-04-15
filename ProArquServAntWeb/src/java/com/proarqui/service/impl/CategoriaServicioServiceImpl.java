package com.proarqui.service.impl;
import com.proarqui.entity.CategoriaServicio;
import com.proarqui.repository.CategoriaServicioRepository;
import com.proarqui.repository.impl.CategoriaServicioRepositoryImpl;
import com.proarqui.service.CategoriaServicioService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 * @author Wilson
 */
public class CategoriaServicioServiceImpl implements CategoriaServicioService {

    private final CategoriaServicioRepository categoriaRepository;

    public CategoriaServicioServiceImpl() {
        this.categoriaRepository = new CategoriaServicioRepositoryImpl();
    }

    public CategoriaServicioServiceImpl(CategoriaServicioRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<CategoriaServicio> listarTodas() {
        try {
            return categoriaRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<CategoriaServicio> listarActivas() {
        try {
            return categoriaRepository.findAllActive();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Optional<CategoriaServicio> buscarPorId(Integer idCategoria) {
        try {
            return categoriaRepository.findById(idCategoria);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public boolean guardar(CategoriaServicio categoria) {
        try {
            if (categoria == null || categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
                return false;
            }
            return categoriaRepository.save(categoria);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(CategoriaServicio categoria) {
        try {
            if (categoria == null || categoria.getIdCategoria() == null) {
                return false;
            }
            return categoriaRepository.update(categoria);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer idCategoria) {
        try {
            if (idCategoria == null) {
                return false;
            }
            return categoriaRepository.deleteById(idCategoria);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}