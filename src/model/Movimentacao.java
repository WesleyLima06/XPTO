package model;


import java.time.LocalDate;


public class Movimentacao {

	private int Id;
	private String tipo;
	private double valor;
	private LocalDate dataMov;
	private int contaId;
	
	public Movimentacao() {}
	
	public Movimentacao(String tipo, double valor, LocalDate dataMov, int contaId) {
		
		
		this.tipo = tipo;
		this.valor = valor;
		this.dataMov = dataMov;
		this.contaId = contaId;
		
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public LocalDate getDataMov() {
		return dataMov;
	}

	public void setDataMov(LocalDate dataMov) {
		this.dataMov = dataMov;
	}

	public int getContaId() {
		return contaId;
	}

	public void setContaId(int contaId) {
		this.contaId = contaId;
	}

	@Override
    public String toString() {
		
		if (tipo == null) return "[?] Tipo inválido";
		
        return String.format("[%s] %s de R$ %.2f em %s",
                "CREDITO".equalsIgnoreCase(tipo) ? "+" : "-",
                tipo, valor, dataMov);
    }
	
}
