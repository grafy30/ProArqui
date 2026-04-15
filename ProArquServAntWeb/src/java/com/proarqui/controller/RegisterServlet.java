package com.proarqui.controller;

import com.proarqui.dto.AuthResult;
import com.proarqui.dto.RegisterRequest;
import com.proarqui.service.AuthService;
import com.proarqui.service.impl.AuthServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.proarqui.enums.RolUsuario;

import java.io.IOException;

/**
 * @author Wilson
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    private AuthService authService;

    @Override
    public void init() throws ServletException {
        this.authService = new AuthServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/auth/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setEmail(request.getParameter("email"));
        registerRequest.setPassword(request.getParameter("password"));
        registerRequest.setConfirmPassword(request.getParameter("confirmPassword"));
        registerRequest.setNombres(request.getParameter("nombres"));
        registerRequest.setNickname(request.getParameter("nickname"));
        registerRequest.setTelefono(request.getParameter("telefono"));
        registerRequest.setDireccion(request.getParameter("direccion"));
        registerRequest.setEmpresa(request.getParameter("empresa"));

        AuthResult result = authService.register(registerRequest);

        if (result.isSuccess()) {
            request.getSession().setAttribute("usuarioLogueado", result.getUsuario());
            request.getSession().setAttribute("perfilLogueado", result.getPerfil());
            request.getSession().setAttribute("clienteLogueado", result.getCliente());

            RolUsuario rol = result.getUsuario().getRol();

            if (rol == RolUsuario.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/user/home");
            }

        } else {
            request.setAttribute("error", result.getMessage());
            request.setAttribute("oldEmail", registerRequest.getEmail());
            request.setAttribute("oldNombres", registerRequest.getNombres());
            request.setAttribute("oldNickname", registerRequest.getNickname());
            request.setAttribute("oldTelefono", registerRequest.getTelefono());
            request.setAttribute("oldDireccion", registerRequest.getDireccion());
            request.setAttribute("oldEmpresa", registerRequest.getEmpresa());

            request.getRequestDispatcher("/jsp/auth/register.jsp").forward(request, response);
        }
    }
}
