<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Atualizar Vendedor</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 50px; }
        .form-group { margin-bottom: 15px; width: 300px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"] { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 15px; background-color: #FF9800; color: white; border: none; cursor: pointer; border-radius: 4px; font-weight: bold; }
        button:hover { background-color: #e68a00; }
        .btn-voltar { background-color: #999; margin-left: 10px; text-decoration: none; padding: 10px 15px; color: white; border-radius: 4px; display: inline-block; }
    </style>
</head>
<body>

    <h2>✏️ Editar Dados do Vendedor</h2>

    <form action="SalesmanServlet" method="post">
        <input type="hidden" name="txtId" value="<%= request.getParameter("id") %>">

        <div class="form-group">
            <label for="txtNome">Nome:</label>
            <input type="text" id="txtNome" name="txtNome" value="<%= request.getParameter("nome") %>" required>
        </div>

        <div class="form-group">
            <label for="txtCidade">Cidade:</label>
            <input type="text" id="txtCidade" name="txtCidade" value="<%= request.getParameter("cidade") %>">
        </div>

        <div class="form-group">
            <label for="txtComissao">Comissão:</label>
            <input type="text" id="txtComissao" name="txtComissao" value="<%= request.getParameter("comissao") %>">
        </div>

        <button type="submit">Atualizar Dados</button>
        <a href="SalesmanServlet?acao=listar" class="btn-voltar">Cancelar</a>
    </form>

</body>
</html>