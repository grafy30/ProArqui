package com.proarqui.controller;
import com.proarqui.entity.CategoriaServicio;
import com.proarqui.service.CategoriaServicioService;
import com.proarqui.service.impl.CategoriaServicioServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author Wilson
 */
@WebServlet(name = "AdminCategoriaServlet", urlPatterns = {
        "/admin/categorias",
        "/admin/categorias/nuevo",
        "/admin/categorias/guardar",
        "/admin/categorias/editar",
        "/admin/categorias/actualizar",
        "/admin/categorias/eliminar"
})
public class AdminCategoriaServlet extends HttpServlet {

    private CategoriaServicioService categoriaService;

    @Override
    public void init() throws ServletException {
        this.categoriaService = new CategoriaServicioServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/categorias":
                listar(request, response);
                break;
            case "/admin/categorias/nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "/admin/categorias/editar":
                mostrarFormularioEditar(request, response);
                break;
            case "/admin/categorias/eliminar":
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
            case "/admin/categorias/guardar":
                guardar(request, response);
                break;
            case "/admin/categorias/actualizar":
                actualizar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<CategoriaServicio> categorias = categoriaService.listarTodas();
        request.setAttribute("categorias", categorias);
        request.getRequestDispatcher("/jsp/admin/categorias/lista.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("modo", "nuevo");
        request.getRequestDispatcher("/jsp/admin/categorias/formulario.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idCategoria = parseInteger(request.getParameter("id"));

        if (idCategoria == null) {
            response.sendRedirect(request.getContextPath() + "/admin/categorias");
            return;
        }

        Optional<CategoriaServicio> categoriaOpt = categoriaService.buscarPorId(idCategoria);

        if (!categoriaOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/admin/categorias");
            return;
        }

        request.setAttribute("modo", "editar");
        request.setAttribute("categoria", categoriaOpt.get());
        request.getRequestDispatcher("/jsp/admin/categorias/formulario.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        CategoriaServicio categoria = buildCategoriaFromRequest(request, false);

        boolean ok = categoriaService.guardar(categoria);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/categorias");
        } else {
            request.setAttribute("error", "No se pudo guardar la categoría.");
            request.setAttribute("modo", "nuevo");
            request.setAttribute("categoria", categoria);
            request.getRequestDispatcher("/jsp/admin/categorias/formulario.jsp").forward(request, response);
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        CategoriaServicio categoria = buildCategoriaFromRequest(request, true);

        if (categoria.getIdCategoria() == null) {
            response.sendRedirect(request.getContextPath() + "/admin/categorias");
            return;
        }

        boolean ok = categoriaService.actualizar(categoria);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/categorias");
        } else {
            request.setAttribute("error", "No se pudo actualizar la categoría.");
            request.setAttribute("modo", "editar");
            request.setAttribute("categoria", categoria);
            request.getRequestDispatcher("/jsp/admin/categorias/formulario.jsp").forward(request, response);
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer idCategoria = parseInteger(request.getParameter("id"));

        if (idCategoria != null) {
            categoriaService.eliminar(idCategoria);
        }

        response.sendRedirect(request.getContextPath() + "/admin/categorias");
    }

    private CategoriaServicio buildCategoriaFromRequest(HttpServletRequest request, boolean includeId) {
        CategoriaServicio categoria = new CategoriaServicio();

        if (includeId) {
            categoria.setIdCategoria(parseInteger(request.getParameter("idCategoria")));
        }

        categoria.setNombre(trimToNull(request.getParameter("nombre")));
        categoria.setDescripcion(trimToNull(request.getParameter("descripcion")));
        categoria.setImagenUrl(trimToNull(request.getParameter("imagenUrl")));

        String colorHex = trimToNull(request.getParameter("colorHex"));
        categoria.setColorHex(colorHex != null ? colorHex : "#3498db");

        Integer ordenVisual = parseInteger(request.getParameter("ordenVisual"));
        categoria.setOrdenVisual(ordenVisual != null ? ordenVisual : 0);

        categoria.setIsActive(request.getParameter("isActive") != null);

        return categoria;
    }

    private Integer parseInteger(String value) {
        try {
            return value != null && !value.trim().isEmpty() ? Integer.parseInt(value.trim()) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }
}