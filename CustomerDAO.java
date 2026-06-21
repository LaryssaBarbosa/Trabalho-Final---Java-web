package br.com.faculdade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.faculdade.conexao.FabricaConexao;
import br.com.faculdade.model.Customer;

public class CustomerDAO {

    // 1. CREATE (Salvar Cliente)
    public void salvar(Customer customer) throws SQLException {
        String sql = "INSERT INTO customer (CUST_NAME, CITY, GRADE, SALESMAN_ID) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, customer.getCustName());
            stmt.setString(2, customer.getCity());
            stmt.setInt(3, customer.getGrade());
            
            if (customer.getSalesmanId() > 0) {
                stmt.setInt(4, customer.getSalesmanId());
            } else {
                stmt.setNull(4, java.sql.Types.INTEGER);
            }
            
            stmt.executeUpdate();
        }
    }

    // 2. READ (Listar trazendo o nome do Vendedor junto através de um INNER JOIN)
    public List<Customer> listarTodos() throws SQLException {
        String sql = "SELECT c.*, s.NAME as SALESMAN_NAME FROM customer c " +
                     "LEFT JOIN salesman s ON c.SALESMAN_ID = s.SALESMAN_ID";
                     
        List<Customer> lista = new ArrayList<>();
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Customer c = new Customer();
                c.setCustomerId(rs.getInt("CUSTOMER_ID"));
                c.setCustName(rs.getString("CUST_NAME"));
                c.setCity(rs.getString("CITY"));
                c.setGrade(rs.getInt("GRADE"));
                c.setSalesmanId(rs.getInt("SALESMAN_ID"));
                c.setSalesmanName(rs.getString("SALESMAN_NAME")); // Nome do vendedor associado
                
                lista.add(c);
            }
        }
        return lista;
    }

    // 3. UPDATE (Atualizar Cliente)
    public void atualizar(Customer customer) throws SQLException {
        String sql = "UPDATE customer SET CUST_NAME = ?, CITY = ?, GRADE = ?, SALESMAN_ID = ? WHERE CUSTOMER_ID = ?";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, customer.getCustName());
            stmt.setString(2, customer.getCity());
            stmt.setInt(3, customer.getGrade());
            
            if (customer.getSalesmanId() > 0) {
                stmt.setInt(4, customer.getSalesmanId());
            } else {
                stmt.setNull(4, java.sql.Types.INTEGER);
            }
            
            stmt.setInt(5, customer.getCustomerId());
            
            stmt.executeUpdate();
        }
    }

    // 4. DELETE (Excluir Cliente)
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM customer WHERE CUSTOMER_ID = ?";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}