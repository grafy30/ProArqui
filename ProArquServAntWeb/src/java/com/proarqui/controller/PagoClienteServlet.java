package com.proarqui.controller;

import com.proarqui.entity.Cliente;
import com.proarqui.entity.Pago;
import com.proarqui.entity.ServicioCliente;
import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.MetodoPago;
import com.proarqui.service.PagoService;
import com.proarqui.service.ServicioClienteService;
import com.proarqui.service.impl.PagoServiceImpl;
import com.proarqui.service.impl.ServicioClienteServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Optional;

@WebServlet(name = "PagoClienteServlet", urlPatterns = {"/user/pago/nuevo"})
public class PagoClienteServlet extends HttpServlet {

    private PagoService pagoService;
    private ServicioClienteService servicioClienteService;

    @Override
    public void init() throws ServletException {
        this.pagoService = new PagoServiceImpl();
        this.servicioClienteService = new ServicioClienteServiceImpl();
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

        Integer idServicioCliente = parseInteger(request.getParameter("idServicioCliente"));

        if (idServicioCliente == null) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }

        Optional<ServicioCliente> scOpt = servicioClienteService.buscarPorId(idServicioCliente);

        if (!scOpt.isPresent() || !scOpt.get().getIdCliente().equals(cliente.getIdUsuario())) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }
        
        ServicioCliente servicioCliente = scOpt.get();

        if (servicioCliente.getPrecioFinal() == null || servicioCliente.getPrecioFinal().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }

        if (servicioCliente.getEstado() == com.proarqui.enums.EstadoServicioCliente.Cancelado) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }

        if (pagoService.existePagoActivoPorServicioCliente(idServicioCliente)) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }        

        request.setAttribute("servicioCliente", scOpt.get());
        request.setAttribute("metodos", MetodoPago.values());
        request.getRequestDispatcher("/jsp/user/pago-checkout.jsp").forward(request, response);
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

        Integer idServicioCliente = parseInteger(request.getParameter("idServicioCliente"));
        Optional<ServicioCliente> scOpt = servicioClienteService.buscarPorId(idServicioCliente);

        if (idServicioCliente == null || !scOpt.isPresent() || !scOpt.get().getIdCliente().equals(cliente.getIdUsuario())) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }
        
        ServicioCliente servicioCliente = scOpt.get();

        if (servicioCliente.getPrecioFinal() == null || servicioCliente.getPrecioFinal().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }

        if (servicioCliente.getEstado() == com.proarqui.enums.EstadoServicioCliente.Cancelado) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }

        if (pagoService.existePagoActivoPorServicioCliente(idServicioCliente)) {
            response.sendRedirect(request.getContextPath() + "/user/mis-contrataciones");
            return;
        }        

        Pago pago = new Pago();
        pago.setIdServicioCliente(idServicioCliente);
        pago.setMonto(parseBigDecimal(request.getParameter("monto")));
        pago.setMetodo(parseMetodo(request.getParameter("metodo")));
        pago.setEstado(EstadoPago.Pendiente);
        pago.setComprobanteUrl(trimToNull(request.getParameter("comprobanteUrl")));
        pago.setObservaciones(trimToNull(request.getParameter("observaciones")));

        boolean ok = pagoService.guardar(pago);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/user/mis-pagos");
        } else {
            request.setAttribute("error", "No se pudo registrar el pago.");
            request.setAttribute("servicioCliente", scOpt.get());
            request.setAttribute("metodos", MetodoPago.values());
            request.setAttribute("pago", pago);
            request.getRequestDispatcher("/jsp/user/pago-checkout.jsp").forward(request, response);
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

    private MetodoPago parseMetodo(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? MetodoPago.valueOf(value.trim()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}
