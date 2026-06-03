<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Jogo"%>

<!DOCTYPE html>
<html>
<head>
    <title>Jogos</title>
    <link rel="stylesheet" href="CSS/GameHub.css">
</head>
<body>

<jsp:include page="menu.jsp"/>

<div class="container">

    <div class="card">

        <h2>Jogos</h2>

        <table class="tabela">

            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Descrição</th>
                <th>Categoria</th>
                <th>Ações</th>
            </tr>

            <%
                List<Jogo> lista =
                        (List<Jogo>) request.getAttribute("lista");

                if(lista != null){
                    for(Jogo j : lista){
            %>

            <tr>

                <td><%= j.getId() %></td>
                <td><%= j.getNome() %></td>
                <td><%= j.getDescricao() %></td>
                <td><%= j.getCategoria().getNome() %></td>

                <td>

                    <a class="btn"
                       href="CJogo?acao=editar&id=<%=j.getId()%>">
                        Editar
                    </a>

                    <a class="btn"
                       href="CJogo?acao=excluir&id=<%=j.getId()%>">
                        Excluir
                    </a>

                </td>

            </tr>

            <%
                    }
                }
            %>

        </table>

    </div>

</div>

</body>
</html>