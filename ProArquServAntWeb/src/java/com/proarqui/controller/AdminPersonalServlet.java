package com.proarqui.controller;

import com.proarqui.entity.Personal;
import com.proarqui.service.PersonalService;
import com.proarqui.service.impl.PersonalServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.Part;
import java.io.File;

/**
 *
 * @author Wilson
 */
@WebServlet(name = "AdminPersonalServlet", urlPatterns = {
    "/admin/personal",
    "/admin/personal/nuevo",
    "/admin/personal/guardar",
    "/admin/personal/editar",
    "/admin/personal/actualizar",
    "/admin/personal/eliminar"
})
@MultipartConfig
public class AdminPersonalServlet extends HttpServlet {

    private PersonalService personalService;

    @Override
    public void init() throws ServletException {
        this.personalService = new PersonalServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/admin/personal":
                listar(request, response);
                break;
            case "/admin/personal/nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "/admin/personal/editar":
                mostrarFormularioEditar(request, response);
                break;
            case "/admin/personal/eliminar":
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
            case "/admin/personal/guardar":
                guardar(request, response);
                break;
            case "/admin/personal/actualizar":
                actualizar(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Personal> personal = personalService.listarTodos();
        request.setAttribute("personal", personal);
        request.getRequestDispatcher("/jsp/admin/personal/lista.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("modo", "nuevo");
        request.getRequestDispatcher("/jsp/admin/personal/formulario.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer idPersonal = parseInteger(request.getParameter("id"));

        if (idPersonal == null) {
            response.sendRedirect(request.getContextPath() + "/admin/personal");
            return;
        }

        Optional<Personal> personalOpt = personalService.buscarPorId(idPersonal);

        if (!personalOpt.isPresent()) {
            response.sendRedirect(request.getContextPath() + "/admin/personal");
            return;
        }

        request.setAttribute("modo", "editar");
        request.setAttribute("personalItem", personalOpt.get());
        request.getRequestDispatcher("/jsp/admin/personal/formulario.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Personal personal = buildFromRequest(request, false);
        boolean ok = personalService.guardar(personal);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/personal");
        } else {
            request.setAttribute("error", "No se pudo guardar el personal.");
            request.setAttribute("modo", "nuevo");
            request.setAttribute("personalItem", personal);
            request.getRequestDispatcher("/jsp/admin/personal/formulario.jsp").forward(request, response);
        }
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Personal personal = buildFromRequest(request, true);

        if (personal.getIdPersonal() == null) {
            response.sendRedirect(request.getContextPath() + "/admin/personal");
            return;
        }

        boolean ok = personalService.actualizar(personal);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/admin/personal");
        } else {
            request.setAttribute("error", "No se pudo actualizar el personal.");
            request.setAttribute("modo", "editar");
            request.setAttribute("personalItem", personal);
            request.getRequestDispatcher("/jsp/admin/personal/formulario.jsp").forward(request, response);
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Integer idPersonal = parseInteger(request.getParameter("id"));

        if (idPersonal != null) {
            personalService.eliminar(idPersonal);
        }

        response.sendRedirect(request.getContextPath() + "/admin/personal");
    }

    private Personal buildFromRequest(HttpServletRequest request, boolean includeId) throws IOException, ServletException {
        Personal personal = new Personal();

        if (includeId) {
            personal.setIdPersonal(parseInteger(request.getParameter("idPersonal")));
        }

        personal.setNombres(trimToNull(request.getParameter("nombres")));
        personal.setCargo(trimToNull(request.getParameter("cargo")));
        personal.setCorreo(trimToNull(request.getParameter("correo")));
        personal.setTelefono(trimToNull(request.getParameter("telefono")));
        personal.setDescripcion(trimToNull(request.getParameter("descripcion")));
        personal.setIsActive(request.getParameter("isActive") != null);

        Part filePart = request.getPart("fotoFile");

        if (filePart != null && filePart.getSize() > 0) {
            String fileName = extractFileName(filePart);

            String uploadPath = getServletContext().getRealPath("") + File.separator + "assets/img/personal";

            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            filePart.write(uploadPath + File.separator + fileName);
            personal.setFotoUrl("assets/img/personal/" + fileName);

        } else {
            if (includeId && personal.getIdPersonal() != null) {
                Optional<Personal> actual = personalService.buscarPorId(personal.getIdPersonal());
                if (actual.isPresent()) {
                    personal.setFotoUrl(actual.get().getFotoUrl());
                }
            } else {
                personal.setFotoUrl(null);
            }
        }

        return personal;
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

    private String extractFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String content : contentDisp.split(";")) {
            if (content.trim().startsWith("filename")) {
                return content.substring(content.indexOf("=") + 2, content.length() - 1);
            }
        }
        return null;
    }
}
