<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faculdade.model.Customer" %>
<%@ page import="br.com.faculdade.model.Salesman" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Nova Ordem de Venda</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 50px; }
        .form-group { margin-bottom: 15px; width: 300px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="number"], input[type="date"], select { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 15px; background-color: #7c3aed; color: white; border: none; cursor: pointer; border-radius: 4px; font-weight: bold; }
        button:hover { background-color: #6d28d9; }
        .btn-voltar { background-color: #4b5563; margin-left: 10px; text-decoration: none; padding: 10px 15px; color: white; border-radius: 4px; display: inline-block; font-size: 14px; font-weight: bold; }
        .btn-home { background-color: #6b7280; margin-left: 5px; text-decoration: none; padding: 10px 15px; color: white; border-radius: 4px; display: inline-block; font-size: 14px; font-weight: bold; }
    </style>
</head>
<body>

    <h2>🛒 Criar Nova Ordem de Venda</h2>

    <form action="OrdersServlet" method="post">
        <div class="form-group">
            <label for="txtOrdNo">Número da Ordem:</label>
            <input type="number" id="txtOrdNo" name="txtOrdNo" required placeholder="Ex: 70001">
        </div>

        <div class="form-group">
            <label for="txtPurchAmt">Valor do Pedido (R$):</label>
            <input type="text" id="txtPurchAmt" name="txtPurchAmt" required placeholder="Ex: 1500.50">
        </div>

        <div class="form-group">
            <label for="txtOrdDate">Data do Pedido:</label>
            <input type="date" id="txtOrdDate" name="txtOrdDate" required>
        </div>

        <div class="form-group">
            <label for="selCliente">Cliente:</label>
            <select id="selCliente" name="selCliente" required>
                <option value="">-- Selecione o Cliente --</option>
                <%
                    List<Customer> clientes = (List<Customer>) request.getAttribute("listaClientes");
                    if (clientes != null) {
                        for (Customer c : clientes) {
                %>
                    <option value="<%= c.getCustomerId() %>"><%= c.getCustName() %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div class="form-group">
            <label for="selVendedor">Vendedor:</label>
            <select id="selVendedor" name="selVendedor" required>
                <option value="">-- Selecione o Vendedor --</option>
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

        <button type="submit">Salvar Ordem</button>
        <a href="OrdersServlet?acao=listar" class="btn-voltar">⬅️ Voltar</a>
        <a href="index.html" class="btn-home">🏠 Menu Principal</a>
    </form>

</body>
</html>