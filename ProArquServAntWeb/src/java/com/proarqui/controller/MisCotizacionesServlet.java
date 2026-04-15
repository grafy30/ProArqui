package com.proarqui.controller;

import com.proarqui.dto.CotizacionVistaDTO;
import com.proarqui.entity.Cliente;
import com.proarqui.service.CotizacionConsultaService;
import com.proarqui.service.impl.CotizacionConsultaServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * @author Wilson
 */
@WebServlet(name = "MisCotizacionesServlet", urlPatterns = {"/user/mis-cotizaciones"})
public class MisCotizacionesServlet extends HttpServlet {

    private CotizacionConsultaService consultaService;

    @Override
    public void init() throws ServletException {
        this.consultaService = new CotizacionConsultaServiceImpl();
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

        List<CotizacionVistaDTO> cotizaciones = consultaService.listarVistaPorCliente(cliente.getIdUsuario());
        request.setAttribute("cotizaciones", cotizaciones);
        request.getRequestDispatcher("/jsp/user/mis-cotizaciones.jsp").forward(request, response);
    }
}
