package com.proarqui.controller;

import com.proarqui.dto.PagoVistaDTO;
import com.proarqui.entity.Cliente;
import com.proarqui.service.PagoConsultaService;
import com.proarqui.service.impl.PagoConsultaServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * @author Wilson
 */
@WebServlet(name = "MisPagosServlet", urlPatterns = {"/user/mis-pagos"})
public class MisPagosServlet extends HttpServlet {

    private PagoConsultaService pagoConsultaService;

    @Override
    public void init() throws ServletException {
        this.pagoConsultaService = new PagoConsultaServiceImpl();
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

        List<PagoVistaDTO> pagos = pagoConsultaService.listarVistaPorCliente(cliente.getIdUsuario());
        request.setAttribute("pagos", pagos);
        request.getRequestDispatcher("/jsp/user/mis-pagos.jsp").forward(request, response);
    }
}
