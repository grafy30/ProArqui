package com.proarqui.controller;

import com.proarqui.entity.Cliente;
import com.proarqui.entity.CotizacionServicio;
import com.proarqui.entity.Servicio;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.service.CotizacionServicioService;
import com.proarqui.service.ServicioService;
import com.proarqui.service.impl.CotizacionServicioServiceImpl;
import com.proarqui.service.impl.ServicioServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.Optional;

/**
 * @author Wilson
 */
@WebServlet(name = "CotizacionNuevaServlet", urlPatterns = {"/cotizacion/nueva"})
public class CotizacionNuevaServlet extends HttpServlet {

    private ServicioService servicioService;
    private CotizacionServicioService cotizacionService;

    @Override
    public void init() throws ServletException {
        this.servicioService = new ServicioServiceImpl();
        this.cotizacionService = new CotizacionServicioServiceImpl();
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

        Integer idServicio = parseInteger(request.getParameter("idServicio"));

        if (idServicio == null) {
            response.sendRedirect(request.getContextPath() + "/servicios");
            return;
        }

        Optional<Servicio> servicioOpt = servicioService.buscarPorId(idServicio);

        if (!servicioOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/servicios");
            return;
        }

        request.setAttribute("servicio", servicioOpt.get());
        request.getRequestDispatcher("/jsp/cotizaciones/nueva.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Cliente cliente = session != null ? (Cliente) session.getAttribute("clienteLogueado") : null;

        if (cliente == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Integer idServicio = parseInteger(request.getParameter("idServicio"));
        Optional<Servicio> servicioOpt = servicioService.buscarPorId(idServicio);

        if (idServicio == null || !servicioOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/servicios");
            return;
        }

        CotizacionServicio cotizacion = new CotizacionServicio();
        cotizacion.setIdCliente(cliente.getIdUsuario());
        cotizacion.setIdServicio(idServicio);
        cotizacion.setTituloProyecto(trimToNull(request.getParameter("tituloProyecto")));
        cotizacion.setUbicacion(trimToNull(request.getParameter("ubicacion")));
        cotizacion.setPresupuestoEstimado(parseBigDecimal(request.getParameter("presupuestoEstimado")));
        cotizacion.setFechaInicioDeseada(parseDate(request.getParameter("fechaInicioDeseada")));
        cotizacion.setDescripcionProyecto(trimToNull(request.getParameter("descripcionProyecto")));
        cotizacion.setAreaAproximada(parseBigDecimal(request.getParameter("areaAproximada")));
        cotizacion.setNumeroAmbientes(parseInteger(request.getParameter("numeroAmbientes")));
        cotizacion.setServiciosAdicionales(trimToNull(request.getParameter("serviciosAdicionales")));
        cotizacion.setTelefonoContacto(trimToNull(request.getParameter("telefonoContacto")));
        cotizacion.setHorarioContacto(trimToNull(request.getParameter("horarioContacto")));
        cotizacion.setComentariosAdicionales(trimToNull(request.getParameter("comentariosAdicionales")));
        cotizacion.setEstadoCotizacion(EstadoCotizacion.Pendiente);
        cotizacion.setPrecioCotizado(null);
        cotizacion.setObservacionesAdmin(null);

        boolean ok = cotizacionService.guardar(cotizacion);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/user/mis-cotizaciones");
        } else {
            request.setAttribute("error", "No se pudo enviar la cotización.");
            request.setAttribute("servicio", servicioOpt.get());
            request.setAttribute("cotizacion", cotizacion);
            request.getRequestDispatcher("/jsp/cotizaciones/nueva.jsp").forward(request, response);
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

    private Date parseDate(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? Date.valueOf(value.trim()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}
