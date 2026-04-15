package com.proarqui.controller;

import com.proarqui.dto.ServicioClienteVistaDTO;
import com.proarqui.entity.Cliente;
import com.proarqui.service.ServicioClienteConsultaService;
import com.proarqui.service.impl.ServicioClienteConsultaServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * @author Wilson
 */
@WebServlet(name = "MisContratacionesServlet", urlPatterns = {"/user/mis-contrataciones"})
public class MisContratacionesServlet extends HttpServlet {

    private ServicioClienteConsultaService consultaService;

    @Override
    public void init() throws ServletException {
        this.consultaService = new ServicioClienteConsultaServiceImpl();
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

        List<ServicioClienteVistaDTO> contrataciones = consultaService.listarVistaPorCliente(cliente.getIdUsuario());
        request.setAttribute("contrataciones", contrataciones);
        request.getRequestDispatcher("/jsp/user/mis-contrataciones.jsp").forward(request, response);
    }
}
