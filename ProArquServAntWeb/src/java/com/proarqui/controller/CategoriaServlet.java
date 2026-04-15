package com.proarqui.controller;
import com.proarqui.entity.CategoriaServicio;
import com.proarqui.service.CategoriaServicioService;
import com.proarqui.service.impl.CategoriaServicioServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * @author Wilson
 */
@WebServlet(name = "CategoriaServlet", urlPatterns = {"/categorias"})
public class CategoriaServlet extends HttpServlet {

    private CategoriaServicioService categoriaService;

    @Override
    public void init() throws ServletException {
        this.categoriaService = new CategoriaServicioServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<CategoriaServicio> categorias = categoriaService.listarActivas();
        request.setAttribute("categorias", categorias);
        request.getRequestDispatcher("/jsp/categorias/lista.jsp").forward(request, response);
    }
}