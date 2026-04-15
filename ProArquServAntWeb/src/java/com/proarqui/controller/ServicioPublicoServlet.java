package com.proarqui.controller;

import com.proarqui.entity.Servicio;
import com.proarqui.service.ServicioService;
import com.proarqui.service.impl.ServicioServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * @author Wilson
 */
@WebServlet(name = "ServicioPublicoServlet", urlPatterns = {"/servicios"})
public class ServicioPublicoServlet extends HttpServlet {

    private ServicioService servicioService;

    @Override
    public void init() throws ServletException {
        this.servicioService = new ServicioServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Servicio> servicios = servicioService.listarActivos();
        request.setAttribute("servicios", servicios);

        request.getRequestDispatcher("/jsp/servicios/lista.jsp").forward(request, response);
    }
}
