package com.proarqui.controller;

import com.proarqui.dto.AuthResult;
import com.proarqui.dto.LoginRequest;
import com.proarqui.service.AuthService;
import com.proarqui.service.impl.AuthServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * @author Wilson
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private AuthService authService;

    @Override
    public void init() throws ServletException {
        this.authService = new AuthServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/auth/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(request.getParameter("email"));
        loginRequest.setPassword(request.getParameter("password"));

        AuthResult result = authService.login(loginRequest);

        if (result.isSuccess()) {
            request.getSession().setAttribute("usuarioLogueado", result.getUsuario());
            request.getSession().setAttribute("perfilLogueado", result.getPerfil());
            request.getSession().setAttribute("clienteLogueado", result.getCliente());

            if (result.getUsuario().getRol() == com.proarqui.enums.RolUsuario.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/user/home");
            }
        } else {
            request.setAttribute("error", result.getMessage());
            request.setAttribute("oldEmail", loginRequest.getEmail());
            request.getRequestDispatcher("/jsp/auth/login.jsp").forward(request, response);
        }
    }
}
