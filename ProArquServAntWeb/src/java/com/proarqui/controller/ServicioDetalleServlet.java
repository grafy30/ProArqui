package com.proarqui.controller;

import com.proarqui.entity.Servicio;
import com.proarqui.service.ServicioService;
import com.proarqui.service.impl.ServicioServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

/**
 * @author Wilson
 */
@WebServlet(name = "ServicioDetalleServlet", urlPatterns = {"/servicio-detalle"})
public class ServicioDetalleServlet extends HttpServlet {

    private ServicioService servicioService;

    @Override
    public void init() throws ServletException {
        this.servicioService = new ServicioServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idServicio = parseInteger(request.getParameter("id"));

        if (idServicio == null) {
            response.sendRedirect(request.getContextPath() + "/servicios");
            return;
        }

        Optional<Servicio> servicioOpt = servicioService.buscarPorId(idServicio);

        if (!servicioOpt.isPresent() || !Boolean.TRUE.equals(servicioOpt.get().getIsActive())) {
            response.sendRedirect(request.getContextPath() + "/servicios");
            return;
        }

        request.setAttribute("servicio", servicioOpt.get());
        request.getRequestDispatcher("/jsp/servicios/detalle.jsp").forward(request, response);
    }

    private Integer parseInteger(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? Integer.parseInt(value.trim()) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
