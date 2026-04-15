package com.proarqui.service.impl;

import com.proarqui.dto.UserDashboardDTO;
import com.proarqui.repository.UserDashboardRepository;
import com.proarqui.repository.impl.UserDashboardRepositoryImpl;
import com.proarqui.service.UserDashboardService;
import java.sql.SQLException;

/**
 * @author Wilson
 */
public class UserDashboardServiceImpl implements UserDashboardService {

    private final UserDashboardRepository dashboardRepository;

    public UserDashboardServiceImpl() {
        this.dashboardRepository = new UserDashboardRepositoryImpl();
    }

    @Override
    public UserDashboardDTO obtenerResumen(int idUsuario) {
        try {
            return dashboardRepository.obtenerResumen(idUsuario);
        } catch (SQLException e) {
            e.printStackTrace();
            return new UserDashboardDTO();
        }
    }
}
