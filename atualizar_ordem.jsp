<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faculdade.model.Customer" %>
<%@ page import="br.com.faculdade.model.Salesman" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Atualizar Ordem de Venda</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 50px; }
        .form-group { margin-bottom: 15px; width: 300px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="number"], input[type="date"], select { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 15px; background-color: #FF9800; color: white; border: none; cursor: pointer; border-radius: 4px; font-weight: bold; }
        button:hover { background-color: #e68a00; }
        .btn-voltar { background-color: #4b5563; margin-left: 10px; text-decoration: none; padding: 10px 15px; color: white; border-radius: 4px; display: inline-block; font-size: 14px; font-weight: bold; }
        .btn-home { background-color: #6b7280; margin-left: 5px; text-decoration: none; padding: 10px 15px; color: white; border-radius: 4px; display: inline-block; font-size: 14px; font-weight: bold; }
    </style>
</head>
<body>

    <h2>✏️ Editar Ordem de Venda</h2>

    <form action="OrdersServlet" method="post">
        <input type="hidden" name="txtIsEdit" value="true">

        <div class="form-group">
            <label for="txtOrdNo">Número da Ordem (Não alterável):</label>
            <input type="number" id="txtOrdNo" name="txtOrdNo" value="<%= request.getParameter("id") %>" readonly style="background-color: #eee;">
        </div>

        <div class="form-group">
            <label for="txtPurchAmt">Valor do Pedido (R$):</label>
            <input type="text" id="txtPurchAmt" name="txtPurchAmt" value="<%= request.getParameter("valor") %>" required>
        </div>

        <div class="form-group">
            <label for="txtOrdDate">Data do Pedido:</label>
            <input type="date" id="txtOrdDate" name="txtOrdDate" value="<%= request.getParameter("data") %>" required>
        </div>

        <div class="form-group">
            <label for="selCliente">Cliente:</label>
            <select id="selCliente" name="selCliente" required>
                <%
                    String cIdAtual = request.getParameter("clienteId");
                    List<Customer> clientes = (List<Customer>) request.getAttribute("listaClientes");
                    if (clientes != null) {
                        for (Customer c : clientes) {
                            boolean verif = String.valueOf(c.getCustomerId()).equals(cIdAtual);
                %>
                    <option value="<%= c.getCustomerId() %>" <%= verif ? "selected" : "" %>><%= c.getCustName() %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div class="form-group">
            <label for="selVendedor">Vendedor:</label>
            <select id="selVendedor" name="selVendedor" required>
                <%
                    String vIdAtual = request.getParameter("vendedorId");
                    List<Salesman> vendedores = (List<Salesman>) request.getAttribute("listaVendedores");
                    if (vendedores != null) {
                        for (Salesman s : vendedores) {
                            boolean verif = String.valueOf(s.getSalesmanId()).equals(vIdAtual);
                %>
                    <option value="<%= s.getSalesmanId() %>" <%= verif ? "selected" : "" %>><%= s.getName() %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <button type="submit">Atualizar Ordem</button>
        <a href="OrdersServlet?acao=listar" class="btn-voltar">❌ Cancelar</a>
        <a href="index.html" class="btn-home">🏠 Menu Principal</a>
    </form>

</body>
</html>