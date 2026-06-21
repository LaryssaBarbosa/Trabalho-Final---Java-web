package br.com.faculdade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.faculdade.conexao.FabricaConexao;
import br.com.faculdade.model.Salesman;

public class SalesmanDAO {

    // 1. CREATE
    public void salvar(Salesman salesman) throws SQLException {
        // Usando 'salesman' em minúsculo igual o banco registrou
        String sql = "INSERT INTO salesman (NAME, CITY, COMMISSION) VALUES (?, ?, ?)";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, salesman.getName());
            stmt.setString(2, salesman.getCity());
            stmt.setBigDecimal(3, salesman.getCommission());
            
            stmt.executeUpdate();
        }
    }

    // 2. READ
    public List<Salesman> listarTodos() throws SQLException {
        String sql = "SELECT * FROM salesman";
        List<Salesman> lista = new ArrayList<>();
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Salesman s = new Salesman();
                
                s.setSalesmanId(rs.getInt(1)); // Pega a primeira coluna (ID)
                s.setName(rs.getString("NAME"));
                s.setCity(rs.getString("CITY"));
                s.setCommission(rs.getBigDecimal("COMMISSION"));
                
                lista.add(s);
            }
        }
        return lista;
    }

 // 3. UPDATE (Atualizar)
    public void atualizar(Salesman salesman) throws SQLException {
        // Ajustado para SALESMAN_ID
        String sql = "UPDATE salesman SET NAME = ?, CITY = ?, COMMISSION = ? WHERE SALESMAN_ID = ?";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, salesman.getName());
            stmt.setString(2, salesman.getCity());
            stmt.setBigDecimal(3, salesman.getCommission());
            stmt.setInt(4, salesman.getSalesmanId());
            
            stmt.executeUpdate();
        }
    }

    // 4. DELETE (Excluir)
    public void excluir(int id) throws SQLException {
        // Ajustado para SALESMAN_ID
        String sql = "DELETE FROM salesman WHERE SALESMAN_ID = ?";
        
        try (Connection conn = FabricaConexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}