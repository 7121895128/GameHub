package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.Categoria;
import model.Jogo;
import negocio.NJogo;

@WebServlet(name = "CJogo", urlPatterns = {"/CJogo"})
public class CJogo extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        NJogo n = new NJogo();

        String acao = request.getParameter("acao");

        if ("excluir".equals(acao)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            n.excluir(id);

            response.sendRedirect("CJogo");

            return;

        }

        if ("editar".equals(acao)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            Jogo jogo = n.consultar(id);

            request.setAttribute("jogo", jogo);

            request.getRequestDispatcher(
                    "editarJogo.jsp")
                    .forward(request, response);

            return;

        }

        List<Jogo> lista = n.listar();

        request.setAttribute("lista", lista);

        request.getRequestDispatcher("listarJogos.jsp")
                .forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String nome = request.getParameter("nome");

        String descricao =
                request.getParameter("descricao");

        Categoria categoria =
                new Categoria(1, "RPG");

        Jogo jogo = new Jogo();

        jogo.setNome(nome);
        jogo.setDescricao(descricao);
        jogo.setCategoria(categoria);

        NJogo n = new NJogo();

        if (id != null && !id.equals("")) {

            jogo.setId(Integer.parseInt(id));

            n.alterar(jogo);

        } else {

            n.inserir(jogo);

        }

        response.sendRedirect("CJogo");

    }

}