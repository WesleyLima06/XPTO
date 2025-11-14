package dao;

import util.Conexao;
import model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ClienteDAO {

	public void inserir(Cliente c) {
		String sql = "INSERT INTO CLIENTE (NOME, CPF_CNPJ, TIPO, TELEFONE) VALUES (?,?,?,?)";
		try (Connection conn = Conexao.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)){
					
					stmt.setString(1, c.getNome());
					stmt.setString(2, c.getCpfCnpj());
					stmt.setString(3, c.getTipo());
					stmt.setString(4, c.getTelefone());
					stmt.executeUpdate();				
					
					System.out.println("Cliente inserido com sucesso!");
					
		}catch(SQLException e) {
			System.out.println("Erro ao inserir cliente" + e.getMessage());
		}
	}
	public List<Cliente> listar(){
		List<Cliente> lista = new ArrayList<>();
		String sql = "SELECT * FROM CLIENTE WHERE ATIVO = 'S' ORDER BY ID";
		try(Connection conn = Conexao.getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)){
			
			
			while (rs.next()) {
				Cliente c = new Cliente();
				c.setId(rs.getInt("ID"));
                c.setNome(rs.getString("NOME"));
                c.setCpfCnpj(rs.getString("CPF_CNPJ"));
                c.setTipo(rs.getString("TIPO"));
                c.setTelefone(rs.getString("TELEFONE"));
                lista.add(c);
			}
		}catch(SQLException e) {
			System.out.println("Erro ao listar clientes: " + e.getMessage());
		}
		return lista;
	}
	
	public void excluir(int id) {
		String sql = "UPDATE CLIENTE SET ATIVO = 'N' WHERE ID = ?";
		try (Connection conn = Conexao.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setInt(1, id);
			int rows = stmt.executeUpdate();
			if (rows > 0)
				System.out.println("Cliente marcado como inativo.");
			else 
				System.out.println("Cliente não encontrado.");
		}catch (SQLException e) {
			System.out.println("Erro ao excluir cliente: " + e.getMessage());
		}
	}
}
