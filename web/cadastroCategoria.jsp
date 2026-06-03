<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Nova Categoria</title>
    <link rel="stylesheet" href="CSS/GameHub.css">
</head>
<body>

<jsp:include page="menu.jsp" />

<div class="container">

    <div class="card">

        <h2>Nova Categoria</h2>

        <form action="CCategoria" method="post">

            <input type="text"
                   name="nome"
                   placeholder="Nome da Categoria">

            <br><br>

            <input type="submit"
                   value="Salvar"
                   class="botao">

        </form>

    </div>

</div>

</body>
</html>