package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Categoria;
import negocio.NCategoria;

@WebServlet(name = "CCategoria", urlPatterns = {"/CCategoria"})
public class CCategoria extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        NCategoria n = new NCategoria();

        String acao = request.getParameter("acao");

        if ("excluir".equals(acao)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            n.excluir(id);

            response.sendRedirect("CCategoria");

            return;

        }

        if ("editar".equals(acao)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            Categoria categoria =
                    n.consultar(id);

            request.setAttribute(
                    "categoria",
                    categoria);

            request.getRequestDispatcher(
                    "editarCategoria.jsp")
                    .forward(request, response);

            return;

        }

        ArrayList<Categoria> lista = n.listar();

        request.setAttribute("lista", lista);

        request.getRequestDispatcher(
                "listarCategorias.jsp")
                .forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String nome =
                request.getParameter("nome");

        Categoria categoria =
                new Categoria();

        categoria.setNome(nome);

        NCategoria n = new NCategoria();

        if (id != null && !id.equals("")) {

            categoria.setId(
                    Integer.parseInt(id));

            n.alterar(categoria);

        } else {

            n.inserir(categoria);

        }

        response.sendRedirect("CCategoria");

    }

}