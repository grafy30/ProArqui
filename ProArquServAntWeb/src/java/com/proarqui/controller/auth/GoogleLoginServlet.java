package com.proarqui.controller.auth;

import com.proarqui.entity.Usuario;
import com.proarqui.enums.RolUsuario;
import com.proarqui.service.UsuarioService;
import com.proarqui.util.GoogleTokenVerifier;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/google-login")
public class GoogleLoginServlet extends HttpServlet {

    private UsuarioService usuarioService;

    @Override
    public void init() throws ServletException {
        usuarioService = new UsuarioService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String credential = request.getParameter("credential");

        System.out.println("===== GOOGLE LOGIN SERVLET =====");
        System.out.println("Credential null? " + (credential == null));
        System.out.println("Credential length: " + (credential != null ? credential.length() : 0));

        if (credential == null || credential.trim().isEmpty()) {
            response.getWriter().write("{\"success\":false,\"message\":\"Token no recibido\"}");
            return;
        }

        try {
            // 🔥 SOLO UNA VEZ
            GoogleTokenVerifier.GoogleUserData googleUser = GoogleTokenVerifier.verify(credential);

            System.out.println("googleUser es null? " + (googleUser == null));

            if (googleUser == null) {
                response.getWriter().write("{\"success\":false,\"message\":\"Token de Google inválido\"}");
                return;
            }

            Usuario usuario = usuarioService.loginOrRegisterWithGoogle(
                    googleUser.getGoogleId(),
                    googleUser.getEmail()
            );

            HttpSession session = request.getSession(true);
            session.setAttribute("usuarioLogueado", usuario);

            String redirect;
            if (usuario.getRol() == RolUsuario.ADMIN) {
                redirect = request.getContextPath() + "/admin/dashboard";
            } else {
                redirect = request.getContextPath() + "/usuario/dashboard";
            }

            response.getWriter().write("{\"success\":true,\"redirect\":\"" + redirect + "\"}");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"success\":false,\"message\":\"Error interno al validar Google Login\"}");
        }
    }
}
