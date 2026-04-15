package com.proarqui.controller;

import com.proarqui.dto.UserDashboardDTO;
import com.proarqui.entity.Cliente;
import com.proarqui.service.UserDashboardService;
import com.proarqui.service.impl.UserDashboardServiceImpl;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * @author Wilson
 */
@WebServlet(name = "UserHomeServlet", urlPatterns = {"/user/home"})
public class UserHomeServlet extends HttpServlet {

    private UserDashboardService dashboardService;

    @Override
    public void init() throws ServletException {
        this.dashboardService = new UserDashboardServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Cliente cliente = session != null ? (Cliente) session.getAttribute("clienteLogueado") : null;

        if (cliente == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        UserDashboardDTO resumen = dashboardService.obtenerResumen(cliente.getIdUsuario());
        request.setAttribute("resumen", resumen);
        request.getRequestDispatcher("/jsp/user/dashboard.jsp").forward(request, response);
    }
}
