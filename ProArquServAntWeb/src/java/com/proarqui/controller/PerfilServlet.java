package com.proarqui.controller;

import com.proarqui.entity.Cliente;
import com.proarqui.entity.Perfil;
import com.proarqui.entity.Usuario;
import com.proarqui.service.PerfilClienteService;
import com.proarqui.service.impl.PerfilClienteServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.Part;
import java.io.File;

/**
 * @author Wilson
 */
@WebServlet(name = "PerfilServlet", urlPatterns = {"/user/perfil"})
@MultipartConfig
public class PerfilServlet extends HttpServlet {

    private PerfilClienteService perfilClienteService;

    @Override
    public void init() throws ServletException {
        this.perfilClienteService = new PerfilClienteServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Usuario usuario = session != null ? (Usuario) session.getAttribute("usuarioLogueado") : null;

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Perfil perfil = perfilClienteService.obtenerPerfil(usuario.getIdUsuario());
        Cliente cliente = perfilClienteService.obtenerCliente(usuario.getIdUsuario());

        request.setAttribute("perfil", perfil);
        request.setAttribute("cliente", cliente);

        request.getRequestDispatcher("/jsp/user/perfil.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Usuario usuario = session != null ? (Usuario) session.getAttribute("usuarioLogueado") : null;

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Perfil perfil = new Perfil();
        perfil.setIdUsuario(usuario.getIdUsuario());
        perfil.setNombres(trimToNull(request.getParameter("nombres")));
        perfil.setNickname(trimToNull(request.getParameter("nickname")));
        Part filePart = request.getPart("fotoFile");

        String fileName = null;

        if (filePart != null && filePart.getSize() > 0) {
            fileName = extractFileName(filePart);

            String uploadPath = getServletContext().getRealPath("") + File.separator + "assets/img/profiles";

            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            filePart.write(uploadPath + File.separator + fileName);

            perfil.setFotoUrl("assets/img/profiles/" + fileName);
        } else {
            // mantener la anterior
            Perfil perfilActual = perfilClienteService.obtenerPerfil(usuario.getIdUsuario());
            if (perfilActual != null) {
                perfil.setFotoUrl(perfilActual.getFotoUrl());
            }
        }

        Cliente cliente = new Cliente();
        cliente.setIdUsuario(usuario.getIdUsuario());
        cliente.setTelefono(trimToNull(request.getParameter("telefono")));
        cliente.setDireccion(trimToNull(request.getParameter("direccion")));
        cliente.setEmpresa(trimToNull(request.getParameter("empresa")));

        Cliente clienteActual = perfilClienteService.obtenerCliente(usuario.getIdUsuario());
        if (clienteActual != null) {
            cliente.setTipoCliente(clienteActual.getTipoCliente());
            cliente.setFechaRegistro(clienteActual.getFechaRegistro());
        }

        boolean ok = perfilClienteService.actualizarPerfilYCliente(perfil, cliente);

        if (ok) {
            session.setAttribute("perfilLogueado", perfilClienteService.obtenerPerfil(usuario.getIdUsuario()));
            session.setAttribute("clienteLogueado", perfilClienteService.obtenerCliente(usuario.getIdUsuario()));

            response.sendRedirect(request.getContextPath() + "/user/perfil");
        } else {
            request.setAttribute("error", "No se pudo actualizar el perfil.");
            request.setAttribute("perfil", perfil);
            request.setAttribute("cliente", cliente);
            request.getRequestDispatcher("/jsp/user/perfil.jsp").forward(request, response);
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
