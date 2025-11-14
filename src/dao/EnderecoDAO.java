package dao;

import model.Endereco;
import util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnderecoDAO {

    public void inserir(Endereco e) {
        String sql = "INSERT INTO ENDERECO (RUA, NUMERO, COMPLEMENTO, BAIRRO, CIDADE, UF, CEP, CLIENTE_ID) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getRua());
            stmt.setString(2, e.getNumero());
            stmt.setString(3, e.getComplemento());
            stmt.setString(4, e.getBairro());
            stmt.setString(5, e.getCidade());
            stmt.setString(6, e.getUf());
            stmt.setString(7, e.getCep());
            stmt.setInt(8, e.getClienteId());
            stmt.executeUpdate();

            System.out.println("✅ Endereço inserido com sucesso!");

        } catch (SQLException ex) {
            System.out.println("❌ Erro ao inserir endereço: " + ex.getMessage());
        }
    }

    public List<Endereco> listarPorCliente(int clienteId) {
        List<Endereco> lista = new ArrayList<>();
        String sql = "SELECT * FROM ENDERECO WHERE CLIENTE_ID = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clienteId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Endereco e = new Endereco();
                e.setId(rs.getInt("ID"));
                e.setRua(rs.getString("RUA"));
                e.setNumero(rs.getString("NUMERO"));
                e.setBairro(rs.getString("BAIRRO"));
                e.setCidade(rs.getString("CIDADE"));
                e.setUf(rs.getString("UF"));
                e.setCep(rs.getString("CEP"));
                lista.add(e);
            }

        } catch (SQLException e) {
            System.out.println("❌ Erro ao listar endereços: " + e.getMessage());
        }
        return lista;
    }
}

