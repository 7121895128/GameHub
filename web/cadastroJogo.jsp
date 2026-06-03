<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Novo Jogo</title>
    <link rel="stylesheet" href="CSS/GameHub.css">
</head>
<body>

<jsp:include page="menu.jsp"/>

<div class="container">

    <div class="card">

        <h2>Novo Jogo</h2>

        <form action="CJogo" method="post">

            <input type="text"
                   name="nome"
                   placeholder="Nome do jogo">

            <br><br>

            <input type="text"
                   name="descricao"
                   placeholder="Descrição">

            <br><br>

            <input type="submit"
                   value="Salvar"
                   class="btn">

        </form>

    </div>

</div>

</body>
</html>