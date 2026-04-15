package com.proarqui.controller;

import com.proarqui.dto.AdminDashboardDTO;
import com.proarqui.service.AdminDashboardService;
import com.proarqui.service.impl.AdminDashboardServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * @author Wilson
 */
@WebServlet(name = "AdminDashboardServlet", urlPatterns = {"/admin/dashboard"})
public class AdminDashboardServlet extends HttpServlet {

    private AdminDashboardService dashboardService;

    @Override
    public void init() throws ServletException {
        this.dashboardService = new AdminDashboardServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AdminDashboardDTO resumen = dashboardService.obtenerResumen();
        request.setAttribute("resumen", resumen);
        request.getRequestDispatcher("/jsp/admin/dashboard.jsp").forward(request, response);
    }
}
