package model;

import java.util.List;

public class Cliente {
	
	private int Id;
	private String nome;
	private String CpfCnpj;
	private String tipo;
	private String telefone;
	private String ativo;
		
	private List<Endereco> enderecos;
	private List<Conta> contas;
	
	public Cliente() {}
		
		public Cliente(String nome, String CpfCnpj, String tipo, String telefone) {
			
			this.nome = nome;
			this.CpfCnpj = CpfCnpj;
			this.tipo = tipo;
			this.telefone = telefone;
			this.ativo = "S";
			
	}

		public int getId() {
			return Id;
		}

		public void setId(int Id) {
			this.Id = Id;
		}
		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getCpfCnpj() {
			return CpfCnpj;
		}

		public void setCpfCnpj(String cpfCnpj) {
			CpfCnpj = cpfCnpj;
		}

		public String getTipo() {
			return tipo;
		}

		public void setTipo(String tipo) {
			this.tipo = tipo;
		}

		public String getTelefone() {
			return telefone;
		}

		public void setTelefone(String telefone) {
			this.telefone = telefone;
		}
		public String getAtivo() {
			return ativo;
		}

		public void setAtivo(String ativo) {
			this.ativo = ativo;
		}
		public List<Endereco>getEndereco(){
			return enderecos;
		}
		public void setEndereco(List<Endereco> enderecos) {
			this.enderecos = enderecos;
		}
		public List<Conta>getConta(){
			return contas;
		}
		public void setconta(List<Conta> contas) {
			this.contas = contas;
		}

		@Override
		public String toString() {
			return "Cliente -> Id =" + Id + ", NOME/EMPRESA = " + nome + ", CPF/CNPJ = " + CpfCnpj + ", Tipo = " + tipo + ", Telefone = "
					+ telefone + ", Ativo = " + ativo + ", Endereço = " + enderecos + ", Conta = " + contas + "]";
		}

		
}




