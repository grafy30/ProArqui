package com.proarqui.service.impl;

import com.proarqui.entity.Personal;
import com.proarqui.repository.PersonalRepository;
import com.proarqui.repository.impl.PersonalRepositoryImpl;
import com.proarqui.service.PersonalService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
public class PersonalServiceImpl implements PersonalService {

    private final PersonalRepository personalRepository;

    public PersonalServiceImpl() {
        this.personalRepository = new PersonalRepositoryImpl();
    }

    public PersonalServiceImpl(PersonalRepository personalRepository) {
        this.personalRepository = personalRepository;
    }

    @Override
    public List<Personal> listarTodos() {
        try {
            return personalRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<Personal> listarActivos() {
        try {
            return personalRepository.findAllActive();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Optional<Personal> buscarPorId(Integer idPersonal) {
        try {
            return personalRepository.findById(idPersonal);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public boolean guardar(Personal personal) {
        try {
            if (!validar(personal)) {
                return false;
            }
            return personalRepository.save(personal);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(Personal personal) {
        try {
            if (personal == null || personal.getIdPersonal() == null || !validar(personal)) {
                return false;
            }
            return personalRepository.update(personal);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer idPersonal) {
        try {
            if (idPersonal == null) {
                return false;
            }
            return personalRepository.deleteById(idPersonal);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean validar(Personal personal) {
        if (personal == null) {
            return false;
        }
        return personal.getNombres() != null && !personal.getNombres().trim().isEmpty();
    }
}
