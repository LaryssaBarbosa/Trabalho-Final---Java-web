<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faculdade.model.Orders" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Ordens de Venda</title>
<style>
    body { font-family: Arial, sans-serif; margin: 40px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    th { background-color: #7c3aed; color: white; }
    tr:nth-child(even) { background-color: #f2f2f2; }
    .btn { padding: 8px 12px; text-decoration: none; border-radius: 4px; color: white; font-size: 14px; margin-right: 5px; display: inline-block; }
    .btn-excluir { background-color: #f44336; }
    .btn-editar { background-color: #FF9800; }
    .btn-novo { background-color: #7c3aed; }
    .btn-home { background-color: #6b7280; }
</style>
</head>
<body>

    <h2>🛍️ Ordens de Venda Cadastradas</h2>
    
    <a href="OrdersServlet?acao=novo" class="btn btn-novo">➕ Nova Ordem de Venda</a>
    <a href="index.html" class="btn btn-home">🏠 Menu Principal</a>
    <br><br>

    <table>
        <tr>
            <th>Nº Ordem</th>
            <th>Valor (R$)</th>
            <th>Data</th>
            <th>Cliente</th>
            <th>Vendedor</th>
            <th>Ações</th>
        </tr>
        <%
            List<Orders> lista = (List<Orders>) request.getAttribute("listaOrdens");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            if (lista != null) {
                for (Orders o : lista) {
        %>
        <tr>
            <td><%= o.getOrdNo() %></td>
            <td><%= String.format("%.2f", o.getPurchAmt()) %></td>
            <td><%= o.getOrdDate() != null ? sdf.format(o.getOrdDate()) : "" %></td>
            <td><%= o.getCustomerName() %></td>
            <td><%= o.getSalesmanName() %></td>
            <td>
                <a href="OrdersServlet?acao=editar&id=<%= o.getOrdNo() %>&valor=<%= o.getPurchAmt() %>&data=<%= o.getOrdDate() %>&clienteId=<%= o.getCustomerId() %>&vendedorId=<%= o.getSalesmanId() %>" 
                   class="btn btn-editar">✏️ Editar</a>

                <a href="OrdersServlet?acao=excluir&id=<%= o.getOrdNo() %>" 
                   class="btn btn-excluir" 
                   onclick="return confirm('Tem certeza que deseja excluir esta ordem?')">❌ Excluir</a>
            </td>
        </tr>
        <% 
                }
            } 
        %>
    </table>

</body>
</html>