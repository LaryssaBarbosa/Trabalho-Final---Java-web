<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faculdade.model.Salesman" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Vendedores</title>
<style>
    body { font-family: Arial, sans-serif; margin: 40px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    th { background-color: #4CAF50; color: white; }
    tr:nth-child(even) { background-color: #f2f2f2; }
    .btn { padding: 8px 12px; text-decoration: none; border-radius: 4px; color: white; font-size: 14px; margin-right: 5px; display: inline-block; }
    .btn-excluir { background-color: #f44336; }
    .btn-editar { background-color: #FF9800; }
    .btn-novo { background-color: #4CAF50; }
    .btn-clientes { background-color: #008CBA; }
    .btn-home { background-color: #6b7280; }
</style>
</head>
<body>

    <h2>Vendedores Cadastrados (CRUD)</h2>
    
    <a href="cadastro_vendedor.html" class="btn btn-novo">➕ Cadastrar Novo Vendedor</a>
    <a href="CustomerServlet?acao=listar" class="btn btn-clientes">👥 Ver Clientes</a>
    <a href="index.html" class="btn btn-home">🏠 Menu Principal</a>
    <br><br>

    <table>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Cidade</th>
            <th>Comissão</th>
            <th>Ações</th>
        </tr>
        <%
            List<Salesman> lista = (List<Salesman>) request.getAttribute("listaVendedores");
            if (lista != null) {
                for (Salesman v : lista) {
        %>
        <tr>
            <td><%= v.getSalesmanId() %></td>
            <td><%= v.getName() %></td>
            <td><%= v.getCity() %></td>
            <td><%= v.getCommission() %></td>
            <td>
                <a href="atualizar.jsp?id=<%= v.getSalesmanId() %>&nome=<%= v.getName() %>&cidade=<%= v.getCity() %>&comissao=<%= v.getCommission() %>" 
                   class="btn btn-editar">✏️ Editar</a>

                <a href="SalesmanServlet?acao=excluir&id=<%= v.getSalesmanId() %>" 
                   class="btn btn-excluir" 
                   onclick="return confirm('Tem certeza que deseja excluir?')">❌ Excluir</a>
            </td>
        </tr>
        <% 
                }
            } 
        %>
    </table>

</body>
</html>