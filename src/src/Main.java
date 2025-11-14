package src;

import dao.*;
import model.*;
import service.RelatorioService;


import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;


public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		ClienteDAO clienteDAO = new ClienteDAO(); 
		ContaDAO contaDAO = new ContaDAO();
		EnderecoDAO enderecoDAO = new EnderecoDAO();
		MovimentacaoDAO movimentacaoDAO = new MovimentacaoDAO();
		RelatorioService relatorioService = new RelatorioService();
		
		int opcao;
		
		do {
			
			System.out.println("\n=== SISTEMA XPTO ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Cadastrar Conta");
            System.out.println("4 - Registrar Movimentação");
            System.out.println("5 - Listar Movimentações");
            System.out.println("6 - Relatório de Saldo (por Cliente)");
            System.out.println("7 - Calcular Receita XPTO");
            System.out.println("8 - Excluir Cliente (lógico)");
            System.out.println("9 - Excluir Conta");
            System.out.println("10 - Relatório de Todos os Clientes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();
            
            switch (opcao) {
            
            case 1:
            	System.out.print("NOME/EMPRESA: ");
            	String nome = sc.nextLine();
            	System.out.print("CPF/CNPJ: ");
            	String CpfCnpj = sc.nextLine();
            	System.out.print("Tipo (PF/PJ): ");
            	String tipo = sc.nextLine().toUpperCase();
            	System.out.print("Telefone: ");
            	String telefone = sc.nextLine();
            	
            	Cliente novo = new Cliente(nome, CpfCnpj, tipo, telefone);
            	clienteDAO.inserir(novo);
            	break;
            
            case 2:
                System.out.println("\n===> LISTA DE CLIENTES <===");
                System.out.println("");
                List<Cliente> clientes = clienteDAO.listar();
                clientes.forEach(System.out::println);
                break;
            
            case 3:
            	System.out.print("ID do cliente: ");
            	int idClienteConta = sc.nextInt();
            	sc.nextLine();
            	System.out.print("Numero da conta: ");
            	String numConta = sc.nextLine();
            	System.out.print("Agência: ");
            	String agencia = sc.nextLine();
            	
            	
            	Conta conta = new Conta(numConta, agencia,0, idClienteConta);
            	contaDAO.inserir(conta);
            	break;
            
            case 4:
            	System.out.print("ID da conta: ");
            	int contaId = sc.nextInt();
            	sc.nextLine();
          
            	System.out.print("Tipo (CREDITO/DEBITO): ");
            	String tipoMov = sc.nextLine().trim().toUpperCase();
            	
            	System.out.print("Valor: ");
            	double valor = sc.nextDouble();
            	
            	Movimentacao m = new Movimentacao (tipoMov, valor, LocalDate.now(), contaId);
            	movimentacaoDAO.inserir(m);
            	break;
            case 5:
            	System.out.print("ID da conta: ");
            	int contaMovId = sc.nextInt();
            	
            	System.out.println("\n === MOVIMENTAÇÕES ===");
            	List<Movimentacao> movs = movimentacaoDAO.listarPorConta(contaMovId);
            	movs.forEach(System.out::println);
            
            case 6:
                System.out.print("ID do cliente: ");
                int idRelatorio = sc.nextInt();

                relatorioService.relatorioSaldoCliente(idRelatorio);
                break;
                
            case 7:
            	relatorioService.calcularReceitaXPTO();
            	break;
            	
            case 8:
            	System.out.print("ID do cliente: ");
            	int idExcluir = sc.nextInt();
            	clienteDAO.excluir(idExcluir);
            	break;
            	
            case 9:
            	System.out.print("ID da conta: ");
            	int idContaExcluir = sc.nextInt();
            	contaDAO.excluir(idContaExcluir);
            	break;
            	
            case 10:
            	relatorioService.relatorioTodosClientes();
            	break;
            	
            case 0:
            	System.out.println("Encerrando o sistema ... :)");
            }
		}while(opcao != 0);
		
		sc.close();
	}
}
