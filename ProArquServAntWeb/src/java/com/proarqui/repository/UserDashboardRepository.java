package com.proarqui.repository;

import com.proarqui.dto.UserDashboardDTO;
import java.sql.SQLException;

/**
 * @author Wilson
 */
public interface UserDashboardRepository {

    UserDashboardDTO obtenerResumen(int idUsuario) throws SQLException;
}
