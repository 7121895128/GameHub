<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Categoria"%>

<%
Categoria categoria =
(Categoria) request.getAttribute("categoria");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Categoria</title>
    <link rel="stylesheet" href="CSS/GameHub.css">
</head>
<body>

<jsp:include page="menu.jsp"/>

<div class="container">

    <div class="card">

        <h2>Editar Categoria</h2>

        <form action="CCategoria" method="post">

            <input type="hidden"
                   name="id"
                   value="<%=categoria.getId()%>">

            <input type="text"
                   name="nome"
                   value="<%=categoria.getNome()%>">

            <br><br>

            <input type="submit"
                   value="Salvar"
                   class="btn">

        </form>

    </div>

</div>

</body>
</html>