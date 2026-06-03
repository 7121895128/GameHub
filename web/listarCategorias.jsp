<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Categoria"%>

<!DOCTYPE html>
<html>
<head>
    <title>Categorias</title>
    <link rel="stylesheet" href="CSS/GameHub.css">
</head>
<body>

<jsp:include page="menu.jsp"/>

<div class="container">

    <div class="card">

        <h2>Categorias</h2>

        <table class="tabela">

            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Ações</th>
            </tr>

            <%
                ArrayList<Categoria> lista =
                (ArrayList<Categoria>)request.getAttribute("lista");

                if(lista != null){
                    for(Categoria c : lista){
            %>

            <tr>

                <td><%= c.getId() %></td>

                <td><%= c.getNome() %></td>

                <td>

    <a class="btn"
       href="CCategoria?acao=editar&id=<%=c.getId()%>">

        Editar

    </a>

    <a class="btn"
       href="CCategoria?acao=excluir&id=<%=c.getId()%>">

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