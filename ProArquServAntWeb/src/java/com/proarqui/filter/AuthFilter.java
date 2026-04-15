package com.proarqui.filter;

import com.proarqui.entity.Usuario;
import com.proarqui.enums.RolUsuario;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * @author Wilson
 */
@WebFilter(filterName = "AuthFilter", urlPatterns = {"/user/*"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        HttpSession session = request.getSession(false);
        Usuario usuarioLogueado = null;

        if (session != null) {
            usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
        }

        // No logueado
        if (usuarioLogueado == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Logueado, pero no es USER
        if (usuarioLogueado.getRol() != RolUsuario.USER) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
