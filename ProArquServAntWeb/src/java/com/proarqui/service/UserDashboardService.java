package com.proarqui.service;

import com.proarqui.dto.UserDashboardDTO;

/**
 * @author Wilson
 */
public interface UserDashboardService {

    UserDashboardDTO obtenerResumen(int idUsuario);
}
