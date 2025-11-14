package dao;

import model.Movimentacao;
import util.Conexao;

import java.sql.*;
//import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class MovimentacaoDAO {

	public void inserir(Movimentacao m) {
		String sql = "INSERT INTO MOVIMENTACAO (TIPO, VALOR, DATA_MOV, CONTA_ID) VALUES(?,?,?,?)";
		try(Connection conn = Conexao.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setString(1, m.getTipo());
			stmt.setDouble(2, m.getValor());
			stmt.setDate(3, Date.valueOf(m.getDataMov()));
			stmt.setInt(4, m.getContaId());
			stmt.executeUpdate();
			
			System.out.println("Movimentação feita com sucesso !");
		}catch (SQLException e) {
			
			System.out.println("Erro ao fazer movimentação" + e.getMessage());
		
		}
	}
	public List<Movimentacao> listarPorConta(int contaId){
		List<Movimentacao> lista = new ArrayList<>();
		String sql = "SELECT * FROM MOVIMENTACAO  WHERE CONTA_ID = ?";
		try(Connection conn = Conexao.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setInt(1, contaId);
			ResultSet rs = stmt.executeQuery();
			
			while (rs.next()) {
				Movimentacao m = new Movimentacao();
				m.setId (rs.getInt("ID"));
				m.setTipo (rs.getString("TIPO"));
				m.setValor (rs.getDouble("VALOR"));
				m.setDataMov (rs.getDate("DATA_MOV").toLocalDate());
				m.setContaId(rs.getInt("CONTA_ID"));
				lista.add(m);
			}
		}catch (SQLException e) {
			System.out.println("Erro ao listar movimentações" + e.getMessage());
		}
		return lista;
	}
}
