package model;

public class Conta{

	private int Id;
	private String numeroConta;
	private String agencia;
	private double saldo;
	private int clienteId;
	
	public Conta() {}

	public Conta(String numeroConta, String agencia, double saldo, int clienteId) {
		
		
		this.numeroConta = numeroConta;
		this.agencia = agencia;
		this.saldo = saldo;
		this.clienteId = clienteId;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(String numeroConta) {
		this.numeroConta = numeroConta;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public int getClienteId() {
		return clienteId;
	}

	public void setClienteId(int clienteId) {
		this.clienteId = clienteId;
	}

	@Override
	public String toString() {
		return "Conta -> Id = " + Id + ", Numero da Conta = " + numeroConta + ", Agencia = " + agencia + ", Saldo = " + saldo
				+ ", ClienteId = " + clienteId + "]";
	}
	
}


