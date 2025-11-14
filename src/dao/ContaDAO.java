package dao;

import model.Conta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.Conexao;

public class ContaDAO {

	public void inserir(Conta c) {
		String sql = "INSERT INTO CONTA(NUMERO_CONTA, AGENCIA, SALDO, CLIENTE_ID)VALUES (?,?,?,?)";
		
		try (Connection conn = Conexao.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1, c.getNumeroConta());
			stmt.setString(2, c.getAgencia());
			stmt.setDouble(3, c.getSaldo());
			stmt.setInt(4, c.getClienteId());
			stmt.executeUpdate();
			
			System.out.println("Conta criada com sucesso");
			
		} catch (SQLException e) {
			System.out.println("Erro ao inserir conta: " + e.getMessage());
		}
	}
		public List<Conta> listarPorCliente(int clienteId){
			List<Conta> contas = new ArrayList<>();
			String sql = "SELECT * FROM WHERE CLIENTE_ID = ? AND ATIVA = 'S'";
			try (Connection conn = Conexao.getConnection();
				 PreparedStatement stmt = conn.prepareStatement(sql)){
				
				stmt.setInt(1, clienteId);
				ResultSet rs = stmt.executeQuery();
				
				while (rs.next()){
					Conta c = new Conta();
					c.setId(rs.getInt("ID"));
					c.setNumeroConta(rs.getString("NUMERO_CONTA"));
					c.setAgencia(rs.getString("AGENCIA"));
					c.setSaldo(rs.getDouble("SALDO"));
					contas.add(c);
				}
					
			} catch (SQLException e) {
				System.out.println("Erro ao listar contas: " + e.getMessage());
			}
			return contas;
		}
		public void excluir(int Id) {
			String verificar ="SELECT COUNT(*) FROM MOVIMENTACAO WHERE CONTA_ID = ?";
			String deleteFisico = "DELETE FROM CONTA WHERE ID = ?";
			String deleteLogico = "UPDATE SET CONTA ATIVA = 'N' WHERE ID = ?";
			
			
			try(Connection conn = Conexao.getConnection();
				PreparedStatement stmtVerifica = conn.prepareStatement(verificar)){
				
				stmtVerifica.setInt(1, Id);
				ResultSet rs = stmtVerifica.executeQuery();
				rs.next();
				int qtdMov = rs.getInt(1);
				
				// Verifica no banco de dados se a conta tem alguma movimentação e definir qual metodo vai ser projetado 
				
				String sql = qtdMov == 0 ? deleteFisico : deleteLogico; 
				try(PreparedStatement stmt = conn.prepareStatement(sql)){
					stmt.setInt(1,  Id);
					stmt.executeUpdate();
				}
				
				if (qtdMov == 0) {
					System.out.println("Conta excluida permanentemente !");
				}else {
					System.out.println("Conta marcada como inativa (possui movimentação)");
				}
			}catch(SQLException e) {
				
				System.out.println("Erro ao excluir conta: " + e.getMessage());
			}
		}
}
