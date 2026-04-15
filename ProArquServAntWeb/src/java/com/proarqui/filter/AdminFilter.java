package com.proarqui.filter;

import com.proarqui.entity.Usuario;
import com.proarqui.enums.RolUsuario;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * @author Wilson
 */
@WebFilter(filterName = "AdminFilter", urlPatterns = {"/admin/*"})
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        Usuario usuario = null;

        if (session != null) {
            usuario = (Usuario) session.getAttribute("usuarioLogueado");
        }

        // ❌ no logueado
        if (usuario == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // ❌ no es admin
        if (usuario.getRol() != RolUsuario.ADMIN) {
            res.sendRedirect(req.getContextPath() + "/user/home");
            return;
        }

        // ✅ acceso permitido
        chain.doFilter(request, response);
    }
}
