package br.com.faculdade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.faculdade.conexao.FabricaConexao;
import br.com.faculdade.model.Orders;

public class OrdersDAO {

    // 1. Salvar novo pedido no banco
    public void salvar(Orders order) throws SQLException {
        String sql = "INSERT INTO orders (ORD_NO, PURCH_AMT, ORD_DATE, CUSTOMER_ID, SALESMAN_ID) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, order.getOrdNo());
            stmt.setDouble(2, order.getPurchAmt());
            stmt.setDate(3, new java.sql.Date(order.getOrdDate().getTime()));
            stmt.setInt(4, order.getCustomerId());
            stmt.setInt(5, order.getSalesmanId());
            
            stmt.executeUpdate();
        }
    }

    // 2. Listar todos os pedidos trazendo os nomes do Cliente e do Vendedor (com INNER JOIN)
    public List<Orders> listarTodos() throws SQLException {
        String sql = "SELECT o.*, c.CUST_NAME as CUSTOMER_NAME, s.NAME as SALESMAN_NAME " +
                     "FROM orders o " +
                     "INNER JOIN customer c ON o.CUSTOMER_ID = c.CUSTOMER_ID " +
                     "INNER JOIN salesman s ON o.SALESMAN_ID = s.SALESMAN_ID";
                     
        List<Orders> lista = new ArrayList<>();
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Orders o = new Orders();
                o.setOrdNo(rs.getInt("ORD_NO"));
                o.setPurchAmt(rs.getDouble("PURCH_AMT"));
                o.setOrdDate(rs.getDate("ORD_DATE"));
                o.setCustomerId(rs.getInt("CUSTOMER_ID"));
                o.setSalesmanId(rs.getInt("SALESMAN_ID"));
                o.setCustomerName(rs.getString("CUSTOMER_NAME"));
                o.setSalesmanName(rs.getString("SALESMAN_NAME"));
                
                lista.add(o);
            }
        }
        return lista;
    }

    // 3. Atualizar dados do pedido
    public void atualizar(Orders order) throws SQLException {
        String sql = "UPDATE orders SET PURCH_AMT = ?, ORD_DATE = ?, CUSTOMER_ID = ?, SALESMAN_ID = ? WHERE ORD_NO = ?";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDouble(1, order.getPurchAmt());
            stmt.setDate(2, new java.sql.Date(order.getOrdDate().getTime()));
            stmt.setInt(3, order.getCustomerId());
            stmt.setInt(4, order.getSalesmanId());
            stmt.setInt(5, order.getOrdNo());
            
            stmt.executeUpdate();
        }
    }

    // 4. Excluir um pedido
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM orders WHERE ORD_NO = ?";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}