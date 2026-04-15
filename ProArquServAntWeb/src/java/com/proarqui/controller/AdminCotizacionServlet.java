package com.proarqui.controller;

import com.proarqui.entity.CotizacionServicio;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.service.CotizacionServicioService;
import com.proarqui.service.impl.CotizacionServicioServiceImpl;
import com.proarqui.dto.CotizacionVistaDTO;
import com.proarqui.service.CotizacionConsultaService;
import com.proarqui.service.impl.CotizacionConsultaServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
@WebServlet(name = "AdminCotizacionServlet", urlPatterns = {
    "/admin/cotizaciones",
    "/admin/cotizaciones/editar",
    "/admin/cotizaciones/actualizar"
})
public class AdminCotizacionServlet extends HttpServlet {

    private CotizacionServicioService cotizacionService;
    private CotizacionConsultaService consultaService;

    @Override
    public void init() throws ServletException {
        this.cotizacionService = new CotizacionServicioServiceImpl();
        this.consultaService = new CotizacionConsultaServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/cotizaciones":
                listar(request, response);
                break;
            case "/admin/cotizaciones/editar":
                mostrarFormularioEditar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/cotizaciones/actualizar":
                actualizar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<CotizacionVistaDTO> cotizaciones = consultaService.listarVistaTodas();
        request.setAttribute("cotizaciones", cotizaciones);
        request.getRequestDispatcher("/jsp/admin/cotizaciones/lista.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idCotizacion = parseInteger(request.getParameter("id"));

        if (idCotizacion == null) {
            response.sendRedirect(request.getContextPath() + "/admin/cotizaciones");
            return;
        }

        Optional<CotizacionServicio> cotizacionOpt = cotizacionService.buscarPorId(idCotizacion);

        if (!cotizacionOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/admin/cotizaciones");
            return;
        }

        request.setAttribute("cotizacion", cotizacionOpt.get());
        request.setAttribute("estados", EstadoCotizacion.values());
        request.getRequestDispatcher("/jsp/admin/cotizaciones/formulario.jsp").forward(request, response);
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CotizacionServicio cotizacion = new CotizacionServicio();
        cotizacion.setIdCotizacion(parseInteger(request.getParameter("idCotizacion")));
        cotizacion.setEstadoCotizacion(parseEstado(request.getParameter("estadoCotizacion")));
        cotizacion.setPrecioCotizado(parseBigDecimal(request.getParameter("precioCotizado")));
        cotizacion.setObservacionesAdmin(trimToNull(request.getParameter("observacionesAdmin")));

        boolean ok = cotizacionService.responderYGenerarContratacion(cotizacion);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/cotizaciones");
        } else {
            request.setAttribute("error", "No se pudo actualizar la cotización.");
            request.setAttribute("cotizacion", cotizacion);
            request.setAttribute("estados", EstadoCotizacion.values());
            request.getRequestDispatcher("/jsp/admin/cotizaciones/formulario.jsp").forward(request, response);
        }
    }

    private Integer parseInteger(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? Integer.parseInt(value.trim()) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private BigDecimal parseBigDecimal(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? new BigDecimal(value.trim()) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private EstadoCotizacion parseEstado(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? EstadoCotizacion.valueOf(value.trim()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}
