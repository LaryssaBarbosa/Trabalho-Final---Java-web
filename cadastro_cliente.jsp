<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faculdade.model.Salesman" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Cadastro de Cliente</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 50px; }
        .form-group { margin-bottom: 15px; width: 300px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], select { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 15px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 4px; font-weight: bold; }
        button:hover { background-color: #45a049; }
        .btn-link { text-decoration: none; padding: 10px 15px; color: white; border-radius: 4px; display: inline-block; font-size: 14px; font-weight: bold; margin-left: 10px; }
        .btn-voltar { background-color: #4b5563; }
        .btn-home { background-color: #6b7280; }
    </style>
</head>
<body>

    <h2>Cadastrar Cliente</h2>

    <form action="CustomerServlet" method="post">
        <div class="form-group">
            <label for="txtNome">Nome do Cliente:</label>
            <input type="text" id="txtNome" name="txtNome" required>
        </div>

        <div class="form-group">
            <label for="txtCidade">Cidade:</label>
            <input type="text" id="txtCidade" name="txtCidade">
        </div>

        <div class="form-group">
            <label for="txtGrade">Grade (Pontuação):</label>
            <input type="text" id="txtGrade" name="txtGrade" placeholder="Ex: 100">
        </div>

        <div class="form-group">
            <label for="selVendedor">Vendedor Responsável:</label>
            <select id="selVendedor" name="selVendedor">
                <option value="">-- Selecione um Vendedor --</option>
                <%
                    List<Salesman> vendedores = (List<Salesman>) request.getAttribute("listaVendedores");
                    if (vendedores != null) {
                        for (Salesman s : vendedores) {
                %>
                    <option value="<%= s.getSalesmanId() %>"><%= s.getName() %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <button type="submit">Salvar Cliente</button>
        <a href="CustomerServlet?acao=listar" class="btn-link btn-voltar">⬅️ Ver Lista</a>
        <a href="index.html" class="btn-link btn-home">🏠 Menu Principal</a>
    </form>

</body>
</html>