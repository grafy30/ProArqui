package com.proarqui.controller;

import com.proarqui.entity.CategoriaServicio;
import com.proarqui.entity.Servicio;
import com.proarqui.service.CategoriaServicioService;
import com.proarqui.service.ServicioService;
import com.proarqui.service.impl.CategoriaServicioServiceImpl;
import com.proarqui.service.impl.ServicioServiceImpl;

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
@WebServlet(name = "AdminServicioServlet", urlPatterns = {
    "/admin/servicios",
    "/admin/servicios/nuevo",
    "/admin/servicios/guardar",
    "/admin/servicios/editar",
    "/admin/servicios/actualizar",
    "/admin/servicios/eliminar"
})
public class AdminServicioServlet extends HttpServlet {

    private ServicioService servicioService;
    private CategoriaServicioService categoriaService;

    @Override
    public void init() throws ServletException {
        this.servicioService = new ServicioServiceImpl();
        this.categoriaService = new CategoriaServicioServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/servicios":
                listar(request, response);
                break;
            case "/admin/servicios/nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "/admin/servicios/editar":
                mostrarFormularioEditar(request, response);
                break;
            case "/admin/servicios/eliminar":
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
            case "/admin/servicios/guardar":
                guardar(request, response);
                break;
            case "/admin/servicios/actualizar":
                actualizar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Servicio> servicios = servicioService.listarTodos();
        request.setAttribute("servicios", servicios);
        request.getRequestDispatcher("/jsp/admin/servicios/lista.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        cargarCategorias(request);
        request.setAttribute("modo", "nuevo");
        request.getRequestDispatcher("/jsp/admin/servicios/formulario.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idServicio = parseInteger(request.getParameter("id"));

        if (idServicio == null) {
            response.sendRedirect(request.getContextPath() + "/admin/servicios");
            return;
        }

        Optional<Servicio> servicioOpt = servicioService.buscarPorId(idServicio);

        if (!servicioOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/admin/servicios");
            return;
        }

        cargarCategorias(request);
        request.setAttribute("modo", "editar");
        request.setAttribute("servicio", servicioOpt.get());
        request.getRequestDispatcher("/jsp/admin/servicios/formulario.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Servicio servicio = buildServicioFromRequest(request, false);
        boolean ok = servicioService.guardar(servicio);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/servicios");
        } else {
            cargarCategorias(request);
            request.setAttribute("error", "No se pudo guardar el servicio.");
            request.setAttribute("modo", "nuevo");
            request.setAttribute("servicio", servicio);
            request.getRequestDispatcher("/jsp/admin/servicios/formulario.jsp").forward(request, response);
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Servicio servicio = buildServicioFromRequest(request, true);

        if (servicio.getIdServicio() == null) {
            response.sendRedirect(request.getContextPath() + "/admin/servicios");
            return;
        }

        boolean ok = servicioService.actualizar(servicio);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/servicios");
        } else {
            cargarCategorias(request);
            request.setAttribute("error", "No se pudo actualizar el servicio.");
            request.setAttribute("modo", "editar");
            request.setAttribute("servicio", servicio);
            request.getRequestDispatcher("/jsp/admin/servicios/formulario.jsp").forward(request, response);
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer idServicio = parseInteger(request.getParameter("id"));

        if (idServicio != null) {
            servicioService.eliminar(idServicio);
        }

        response.sendRedirect(request.getContextPath() + "/admin/servicios");
    }

    private void cargarCategorias(HttpServletRequest request) {
        List<CategoriaServicio> categorias = categoriaService.listarActivas();
        request.setAttribute("categorias", categorias);
    }

    private Servicio buildServicioFromRequest(HttpServletRequest request, boolean includeId) {
        Servicio servicio = new Servicio();

        if (includeId) {
            servicio.setIdServicio(parseInteger(request.getParameter("idServicio")));
        }

        servicio.setIdCategoria(parseInteger(request.getParameter("idCategoria")));
        servicio.setNombre(trimToNull(request.getParameter("nombre")));
        servicio.setDescripcion(trimToNull(request.getParameter("descripcion")));
        servicio.setPrecioBase(parseBigDecimal(request.getParameter("precioBase")));
        servicio.setDuracionEstimadaDias(parseInteger(request.getParameter("duracionEstimadaDias")));
        servicio.setImagenUrl(trimToNull(request.getParameter("imagenUrl")));
        servicio.setIsActive(request.getParameter("isActive") != null);

        return servicio;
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

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}
