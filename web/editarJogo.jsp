<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Jogo"%>

<%
Jogo jogo =
(Jogo) request.getAttribute("jogo");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Jogo</title>
    <link rel="stylesheet" href="CSS/GameHub.css">
</head>
<body>

<jsp:include page="menu.jsp"/>

<div class="container">

<div class="card">

<h2>Editar Jogo</h2>

<form action="CJogo" method="post">

<input type="hidden"
       name="id"
       value="<%=jogo.getId()%>">

<input type="text"
       name="nome"
       value="<%=jogo.getNome()%>">

<br><br>

<input type="text"
       name="descricao"
       value="<%=jogo.getDescricao()%>">

<br><br>

<input type="submit"
       value="Salvar"
       class="btn">

</form>

</div>

</div>

</body>
</html>