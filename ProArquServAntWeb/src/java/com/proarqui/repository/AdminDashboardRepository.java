package com.proarqui.repository;

import com.proarqui.dto.AdminDashboardDTO;
import java.sql.SQLException;

/**
 * @author Wilson
 */
public interface AdminDashboardRepository {

    AdminDashboardDTO obtenerResumen() throws SQLException;
}
