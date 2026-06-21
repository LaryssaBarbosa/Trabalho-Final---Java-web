<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faculdade.model.Customer" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Clientes</title>
<style>
    body { font-family: Arial, sans-serif; margin: 40px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    th { background-color: #008CBA; color: white; }
    tr:nth-child(even) { background-color: #f2f2f2; }
    .btn { padding: 8px 12px; text-decoration: none; border-radius: 4px; color: white; font-size: 14px; margin-right: 5px; display: inline-block; }
    .btn-excluir { background-color: #f44336; }
    .btn-editar { background-color: #FF9800; }
    .btn-novo { background-color: #4CAF50; }
    .btn-vendedores { background-color: #4b5563; }
    .btn-home { background-color: #6b7280; }
</style>
</head>
<body>

    <h2>Clientes Cadastrados</h2>
    
    <a href="CustomerServlet?acao=novo" class="btn btn-novo">➕ Cadastrar Novo Cliente</a>
    <a href="SalesmanServlet?acao=listar" class="btn btn-vendedores">👤 Ver Vendedores</a>
    <a href="index.html" class="btn btn-home">🏠 Menu Principal</a>
    <br><br>

    <table>
        <tr>
            <th>ID</th>
            <th>Nome do Cliente</th>
            <th>Cidade</th>
            <th>Grade (Nota)</th>
            <th>Vendedor Responsável</th>
            <th>Ações</th>
        </tr>
        <%
            List<Customer> lista = (List<Customer>) request.getAttribute("listaClientes");
            if (lista != null) {
                for (Customer c : lista) {
        %>
        <tr>
            <td><%= c.getCustomerId() %></td>
            <td><%= c.getCustName() %></td>
            <td><%= c.getCity() %></td>
            <td><%= c.getGrade() %></td>
            <td><%= c.getSalesmanName() != null ? c.getSalesmanName() : "Nenhum" %></td>
            <td>
                <a href="CustomerServlet?acao=editar&id=<%= c.getCustomerId() %>&nome=<%= c.getCustName() %>&cidade=<%= c.getCity() %>&grade=<%= c.getGrade() %>&vendedorId=<%= c.getSalesmanId() %>" 
                   class="btn btn-editar">✏️ Editar</a>

                <a href="CustomerServlet?acao=excluir&id=<%= c.getCustomerId() %>" 
                   class="btn btn-excluir" 
                   onclick="return confirm('Tem certeza que deseja excluir este cliente?')">❌ Excluir</a>
            </td>
        </tr>
        <% 
                }
            } 
        %>
    </table>

</body>
</html>