package service;

import java.sql.*;
import util.Conexao;


public class RelatorioService {

	public void relatorioSaldoCliente (int clienteId) {
		String sql = """
	            SELECT c.NOME, ct.NUMERO_CONTA, ct.SALDO
	            FROM CLIENTE c
	            JOIN CONTA ct ON c.ID = ct.CLIENTE_ID
	            WHERE c.ID = ? AND ct.ATIVA = 'S'
	        """; 
		
		try(Connection conn = Conexao.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setInt(1, clienteId);
			ResultSet rs = stmt.executeQuery();
			
			System.out.println("\n ===== SALDOS DO CLIENTE ====");
			while (rs.next()) {
				System.out.printf("Cliente: %s | Conta: %s | Saldo: R$ %.2f%n",
						rs.getString("NOME"),
						rs.getString("NUMERO_CONTA"),
						rs.getDouble("SALDO"));
			}
			
		}catch (SQLException e) {
			System.out.println("Erro ao gerar relatório:  " + e.getLocalizedMessage());
		}
	}
	public void calcularReceitaXPTO() {
		
		String call = "{call CALCULA_RECITA_XPTO(?)}";
		try(Connection conn = Conexao.getConnection();
			CallableStatement cs = conn.prepareCall(call)){
			
			cs.registerOutParameter(1, Types.NUMERIC);
			cs.execute();
			double total = cs.getDouble(1);
			
			System.out.printf("Receita total da XPTO: R$ %.2f%n", total);
		}catch (SQLException e) {
			System.out.println("Erro ao calcular receita: " + e.getMessage());
		}	
	}
	public void relatorioTodosClientes() {
		String sql = """
            SELECT 
                c.ID, c.NOME, c.TIPO, NVL(SUM(ct.SALDO),0) AS SALDO_TOTAL
            FROM CLIENTE c
            LEFT JOIN CONTA ct ON ct.CLIENTE_ID = c.ID AND ct.ATIVA = 'S'
            WHERE c.ATIVO = 'S'
            GROUP BY c.ID, c.NOME, c.TIPO
            ORDER BY c.NOME
        """;
		
		try(Connection conn = Conexao.getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)){
			
			System.out.printf("\n === RELATÓRIO DE TODOS OS CLIENTES ===");
			
			while (rs.next()) {
				System.out.printf("ID:  | Nome: | Tipo: | Saldo total: ",
						rs.getInt("ID"),
						rs.getString("NOME"),
						rs.getString("TIPO"),
						rs.getDouble("SALDO_TOTAL"));
			}			
		}catch (SQLException e) {
			System.out.println("Erro ao gerar relatório geral : " + e.getMessage());
		}
	}
}