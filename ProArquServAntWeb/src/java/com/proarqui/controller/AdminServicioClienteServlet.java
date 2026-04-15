package com.proarqui.controller;

import com.proarqui.dto.ServicioClienteVistaDTO;
import com.proarqui.entity.Cliente;
import com.proarqui.entity.Personal;
import com.proarqui.entity.Servicio;
import com.proarqui.entity.ServicioCliente;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.service.ClienteService;
import com.proarqui.service.PersonalService;
import com.proarqui.service.ServicioClienteConsultaService;
import com.proarqui.service.ServicioClienteService;
import com.proarqui.service.ServicioService;
import com.proarqui.service.impl.ClienteServiceImpl;
import com.proarqui.service.impl.PersonalServiceImpl;
import com.proarqui.service.impl.ServicioClienteConsultaServiceImpl;
import com.proarqui.service.impl.ServicioClienteServiceImpl;
import com.proarqui.service.impl.ServicioServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Optional;

/**
 * @author Wilson
 */
@WebServlet(name = "AdminServicioClienteServlet", urlPatterns = {
    "/admin/contrataciones",
    "/admin/contrataciones/nuevo",
    "/admin/contrataciones/guardar",
    "/admin/contrataciones/editar",
    "/admin/contrataciones/actualizar",
    "/admin/contrataciones/eliminar"
})
public class AdminServicioClienteServlet extends HttpServlet {

    private ServicioClienteService servicioClienteService;
    private ServicioClienteConsultaService consultaService;
    private ClienteService clienteService;
    private ServicioService servicioService;
    private PersonalService personalService;

    @Override
    public void init() throws ServletException {
        this.servicioClienteService = new ServicioClienteServiceImpl();
        this.consultaService = new ServicioClienteConsultaServiceImpl();
        this.clienteService = new ClienteServiceImpl();
        this.servicioService = new ServicioServiceImpl();
        this.personalService = new PersonalServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/contrataciones":
                listar(request, response);
                break;
            case "/admin/contrataciones/nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "/admin/contrataciones/editar":
                mostrarFormularioEditar(request, response);
                break;
            case "/admin/contrataciones/eliminar":
                eliminar(request, response);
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
            case "/admin/contrataciones/guardar":
                guardar(request, response);
                break;
            case "/admin/contrataciones/actualizar":
                actualizar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<ServicioClienteVistaDTO> contrataciones = consultaService.listarVistaTodos();
        request.setAttribute("contrataciones", contrataciones);
        request.getRequestDispatcher("/jsp/admin/contrataciones/lista.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        cargarCombos(request);
        request.setAttribute("modo", "nuevo");
        request.getRequestDispatcher("/jsp/admin/contrataciones/formulario.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idServicioCliente = parseInteger(request.getParameter("id"));

        if (idServicioCliente == null) {
            response.sendRedirect(request.getContextPath() + "/admin/contrataciones");
            return;
        }

        Optional<ServicioCliente> scOpt = servicioClienteService.buscarPorId(idServicioCliente);

        if (!scOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/admin/contrataciones");
            return;
        }

        cargarCombos(request);
        request.setAttribute("modo", "editar");
        request.setAttribute("servicioCliente", scOpt.get());
        request.getRequestDispatcher("/jsp/admin/contrataciones/formulario.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServicioCliente sc = buildFromRequest(request, false);        
        if (sc.getIdPersonalAsignado() != null) {
            Optional<Personal> personalOpt = personalService.buscarPorId(sc.getIdPersonalAsignado());
            if (!personalOpt.isPresent() || !Boolean.TRUE.equals(personalOpt.get().getIsActive())) {
                cargarCombos(request);
                request.setAttribute("error", "El personal seleccionado no está activo.");
                request.setAttribute("modo", "nuevo");
                request.setAttribute("servicioCliente", sc);
                request.getRequestDispatcher("/jsp/admin/contrataciones/formulario.jsp").forward(request, response);
                return;
            }
        }
        boolean ok = servicioClienteService.guardar(sc);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/contrataciones");
        } else {
            cargarCombos(request);
            request.setAttribute("error", "No se pudo guardar la contratación.");
            request.setAttribute("modo", "nuevo");
            request.setAttribute("servicioCliente", sc);
            request.getRequestDispatcher("/jsp/admin/contrataciones/formulario.jsp").forward(request, response);
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServicioCliente sc = buildFromRequest(request, true);

        if (sc.getIdServicioCliente() == null) {
            response.sendRedirect(request.getContextPath() + "/admin/contrataciones");
            return;
        }

        if (sc.getIdPersonalAsignado() != null) {
            Optional<Personal> personalOpt = personalService.buscarPorId(sc.getIdPersonalAsignado());
            if (!personalOpt.isPresent() || !Boolean.TRUE.equals(personalOpt.get().getIsActive())) {
                cargarCombos(request);
                request.setAttribute("error", "El personal seleccionado no está activo.");
                request.setAttribute("modo", "editar");
                request.setAttribute("servicioCliente", sc);
                request.getRequestDispatcher("/jsp/admin/contrataciones/formulario.jsp").forward(request, response);
                return;
            }
        }
        boolean ok = servicioClienteService.actualizar(sc);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/contrataciones");
        } else {
            cargarCombos(request);
            request.setAttribute("error", "No se pudo actualizar la contratación.");
            request.setAttribute("modo", "editar");
            request.setAttribute("servicioCliente", sc);
            request.getRequestDispatcher("/jsp/admin/contrataciones/formulario.jsp").forward(request, response);
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Integer idServicioCliente = parseInteger(request.getParameter("id"));

        if (idServicioCliente != null) {
            servicioClienteService.eliminar(idServicioCliente);
        }

        response.sendRedirect(request.getContextPath() + "/admin/contrataciones");
    }

    private void cargarCombos(HttpServletRequest request) {
        List<Cliente> clientes = clienteService.listarTodos();
        List<Servicio> servicios = servicioService.listarActivos();
        List<Personal> personal = personalService.listarActivos();

        request.setAttribute("clientes", clientes);
        request.setAttribute("servicios", servicios);
        request.setAttribute("personal", personal);
        request.setAttribute("estados", EstadoServicioCliente.values());
    }

    private ServicioCliente buildFromRequest(HttpServletRequest request, boolean includeId) {
        ServicioCliente sc = new ServicioCliente();

        if (includeId) {
            sc.setIdServicioCliente(parseInteger(request.getParameter("idServicioCliente")));
        }

        sc.setIdCliente(parseInteger(request.getParameter("idCliente")));
        sc.setIdServicio(parseInteger(request.getParameter("idServicio")));
        sc.setIdPersonalAsignado(parseInteger(request.getParameter("idPersonalAsignado")));
        sc.setIdVenta(parseInteger(request.getParameter("idVenta")));
        sc.setFechaInicio(parseDate(request.getParameter("fechaInicio")));
        sc.setFechaFin(parseDate(request.getParameter("fechaFin")));
        sc.setEstado(parseEstado(request.getParameter("estado")));
        sc.setPrecioFinal(parseBigDecimal(request.getParameter("precioFinal")));
        sc.setDetalles(trimToNull(request.getParameter("detalles")));
        sc.setCalificacion(parseInteger(request.getParameter("calificacion")));
        sc.setComentarios(trimToNull(request.getParameter("comentarios")));

        return sc;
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

    private EstadoServicioCliente parseEstado(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? EstadoServicioCliente.valueOf(value.trim()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}
