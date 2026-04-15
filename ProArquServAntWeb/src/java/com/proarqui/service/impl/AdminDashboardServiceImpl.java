package com.proarqui.service.impl;

import com.proarqui.dto.AdminDashboardDTO;
import com.proarqui.repository.AdminDashboardRepository;
import com.proarqui.repository.impl.AdminDashboardRepositoryImpl;
import com.proarqui.service.AdminDashboardService;

import java.sql.SQLException;

/**
 * @author Wilson
 */
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final AdminDashboardRepository dashboardRepository;

    public AdminDashboardServiceImpl() {
        this.dashboardRepository = new AdminDashboardRepositoryImpl();
    }

    @Override
    public AdminDashboardDTO obtenerResumen() {
        try {
            return dashboardRepository.obtenerResumen();
        } catch (SQLException e) {
            e.printStackTrace();
            return new AdminDashboardDTO();
        }
    }
}
