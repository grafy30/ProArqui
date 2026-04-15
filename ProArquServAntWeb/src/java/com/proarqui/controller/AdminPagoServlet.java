package com.proarqui.controller;

import com.proarqui.dto.PagoVistaDTO;
import com.proarqui.entity.Pago;
import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.MetodoPago;
import com.proarqui.service.PagoConsultaService;
import com.proarqui.service.PagoService;
import com.proarqui.service.impl.PagoConsultaServiceImpl;
import com.proarqui.service.impl.PagoServiceImpl;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.service.ServicioClienteService;
import com.proarqui.service.impl.ServicioClienteServiceImpl;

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
@WebServlet(name = "AdminPagoServlet", urlPatterns = {
    "/admin/pagos",
    "/admin/pagos/nuevo",
    "/admin/pagos/guardar",
    "/admin/pagos/editar",
    "/admin/pagos/actualizar"
})
public class AdminPagoServlet extends HttpServlet {

    private PagoService pagoService;
    private PagoConsultaService pagoConsultaService;
    private ServicioClienteService servicioClienteService;

    @Override
    public void init() throws ServletException {
        this.pagoService = new PagoServiceImpl();
        this.pagoConsultaService = new PagoConsultaServiceImpl();
        this.servicioClienteService = new ServicioClienteServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/pagos":
                listar(request, response);
                break;
            case "/admin/pagos/nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "/admin/pagos/editar":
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
            case "/admin/pagos/guardar":
                guardar(request, response);
                break;
            case "/admin/pagos/actualizar":
                actualizar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<PagoVistaDTO> pagos = pagoConsultaService.listarVistaTodos();
        request.setAttribute("pagos", pagos);
        request.getRequestDispatcher("/jsp/admin/pagos/lista.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("metodos", MetodoPago.values());
        request.getRequestDispatcher("/jsp/admin/pagos/formulario-nuevo.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idPago = parseInteger(request.getParameter("id"));

        if (idPago == null) {
            response.sendRedirect(request.getContextPath() + "/admin/pagos");
            return;
        }

        Optional<Pago> pagoOpt = pagoService.buscarPorId(idPago);

        if (!pagoOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/admin/pagos");
            return;
        }

        request.setAttribute("pago", pagoOpt.get());
        request.setAttribute("estados", EstadoPago.values());
        request.getRequestDispatcher("/jsp/admin/pagos/formulario-editar.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Pago pago = new Pago();
        pago.setIdServicioCliente(parseInteger(request.getParameter("idServicioCliente")));
        pago.setMonto(parseBigDecimal(request.getParameter("monto")));
        pago.setMetodo(parseMetodo(request.getParameter("metodo")));
        pago.setEstado(EstadoPago.Pendiente);
        pago.setComprobanteUrl(trimToNull(request.getParameter("comprobanteUrl")));
        pago.setObservaciones(trimToNull(request.getParameter("observaciones")));

        boolean ok = pagoService.guardar(pago);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/pagos");
        } else {
            request.setAttribute("error", "No se pudo registrar el pago.");
            request.setAttribute("pago", pago);
            request.setAttribute("metodos", MetodoPago.values());
            request.getRequestDispatcher("/jsp/admin/pagos/formulario-nuevo.jsp").forward(request, response);
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Pago pago = new Pago();
        pago.setIdPago(parseInteger(request.getParameter("idPago")));
        pago.setEstado(parseEstado(request.getParameter("estado")));
        pago.setObservaciones(trimToNull(request.getParameter("observaciones")));

        boolean ok = pagoService.actualizarEstado(pago);

        if (ok && pago.getEstado() == EstadoPago.Completado) {
            Optional<Pago> pagoActualizado = pagoService.buscarPorId(pago.getIdPago());
            if (pagoActualizado.isPresent()) {
                Optional<com.proarqui.entity.ServicioCliente> scOpt
                        = servicioClienteService.buscarPorId(pagoActualizado.get().getIdServicioCliente());

                if (scOpt.isPresent() && scOpt.get().getEstado() == EstadoServicioCliente.Contratado) {
                    servicioClienteService.actualizarEstado(
                            pagoActualizado.get().getIdServicioCliente(),
                            EstadoServicioCliente.En_Proceso
                    );
                }
            }
        }

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/pagos");
        } else {
            request.setAttribute("error", "No se pudo actualizar el pago.");
            request.setAttribute("pago", pago);
            request.setAttribute("estados", EstadoPago.values());
            request.getRequestDispatcher("/jsp/admin/pagos/formulario-editar.jsp").forward(request, response);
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

    private EstadoPago parseEstado(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? EstadoPago.valueOf(value.trim()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}
