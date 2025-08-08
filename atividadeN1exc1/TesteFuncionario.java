package atividadeN1exc1;

import java.util.Scanner;

public class TesteFuncionario {

	public static void main(String[] args) {
		
		// ( ORDEM PARAMETROS = CODIGO / NOME / CARGO / SALARIO FIXO )
		FuncionarioAssalariado funcionarioA1 = new FuncionarioAssalariado(1,"Daniel","Programador",3000);
		FuncionarioAssalariado funcionarioA2 = new FuncionarioAssalariado(2,"Amanda","Recepcionista",1850);
		
		// ( ORDEM PARAMETROS = CODIGO / NOME / CARGO / SALARIO FIXO / TOTAL DE QUANTIDADE DE HORAS TRABALHADAS (HORA EXTRA > 40))
		FuncionarioHorista funcionarioH1 = new FuncionarioHorista(3,"Diogo","Professor",1500,41);
		FuncionarioHorista funcionarioH2 = new FuncionarioHorista(4,"Vanessa","Professora",1000,46);
		
		// ( ORDEM PARAMETROS = CODIGO / NOME / CARGO / VALOR DA VENDA / COMISSÃO )
		FuncionarioComissionado funcionarioC1 = new FuncionarioComissionado(5,"Luis","Vendedor",30000,5);
		FuncionarioComissionado funcionarioC2 = new FuncionarioComissionado(6,"Lais","Vendedora",132500,8);
		
		// ( ORDEM PARAMETROS = CODIGO / NOME / CARGO / VALOR DA VENDA / COMISSÃO / SALARIO BASE )
		FuncionarioAssalariadoComissionado funcionarioAC1 = new FuncionarioAssalariadoComissionado(7,"Gabriel","Vendedor",132500,8,2000);
		FuncionarioAssalariadoComissionado funcionarioAC2 = new FuncionarioAssalariadoComissionado(8,"Gabriela","Vendedora",5000,3,5000);
		
		Scanner scanner = new Scanner(System.in);
        String opcao;

        do {
        	System.out.println("\n----------- FOLHA DE PAGAMENTO ------------");
            System.out.println("SELECIONE O FUNCIONÁRIO QUE DESEJA CONSULTAR:");
            System.out.println("1 - FUNCIONÁRIO ASSALARIADO");
            System.out.println("2 - FUNCIONÁRIO HORISTA");
            System.out.println("3 - FUNCIONÁRIO COMISSIONADO");
            System.out.println("4 - FUNCIONÁRIO ASSALARIADO E COMISSIONADO");
            System.out.println("0 - SAIR");
            System.out.print("OPÇÃO SELECIONADA:\n");
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioA1.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioA1.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioA1.getCargo());
                	System.out.printf("SALÁRIO FIXO: %.2f\n", funcionarioA1.getSalarioFixo());
                	System.out.println("-----------------------------------------------");
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioA2.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioA2.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioA2.getCargo());
                	System.out.printf("SALÁRIO FIXO: %.2f\n", funcionarioA2.getSalarioFixo());
                    break;
                case "2":
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioH1.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioH1.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioH1.getCargo());
                	System.out.printf("SALÁRIO FIXO:  %.2f\n" , funcionarioH1.getSalarioFixo());
                	System.out.println("TOTAL DE HORAS TRABALHADAS:" + funcionarioH1.gethoraTrabalhadas());
                	System.out.printf("SALÁRIO TOTAL: %.2f\n" , funcionarioH1.salarioHoraExtra());
                	System.out.println("-----------------------------------------------");
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioH2.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioH2.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioH2.getCargo());
                	System.out.printf("SALÁRIO FIXO: %.2f\n" , funcionarioH2.getSalarioFixo());
                	System.out.println("TOTAL DE HORAS TRABALHADAS:" + funcionarioH2.gethoraTrabalhadas());
                	System.out.printf("SALÁRIO TOTAL: %.2f\n" , funcionarioH2.salarioHoraExtra());
                    break;
                case "3":
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioC1.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioC1.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioC1.getCargo());
                	System.out.printf("VENDAS REALIZADAS: %.2f\n" , funcionarioC1.getVenda());
                	System.out.println("% DE COMISSÃO SOBRE AS VENDAS: " + funcionarioC1.getComissao());
                	System.out.printf("COMISSÃO RECEBIDA: %.2f\n" , funcionarioC1.pagamentoComissao());
                	System.out.println("-----------------------------------------------");
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioC2.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioC2.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioC2.getCargo());
                	System.out.printf("VENDAS REALIZADAS: %.2f\n" , funcionarioC2.getVenda());
                	System.out.println("% DE COMISSÃO SOBRE AS VENDAS: " + funcionarioC2.getComissao());
                	System.out.printf("COMISSÃO RECEBIDA: %.2f\n" , funcionarioC2.pagamentoComissao());
                    break;
                case "4":
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioAC1.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioAC1.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioAC1.getCargo());
                	System.out.printf("VENDAS REALIZADAS: %.2f\n" , funcionarioAC1.getVenda());
                	System.out.println("% DE COMISSÃO SOBRE AS VENDAS: " + funcionarioAC1.getComissao());
                	System.out.printf("COMISSÃO RECEBIDA: %.2f\n" , funcionarioAC1.pagamentoComissao());
                	System.out.printf("SALÁRIO BASE: %.2f\n" , funcionarioAC1.getSalarioBase());
                	System.out.printf("SALÁRIO TOTAL (BASE + COMISSÃO): %.2f\n" , funcionarioAC1.pagamentoComissionadoAssalariado());
                	System.out.println("-----------------------------------------------");
                	System.out.println("CÓDIGO DO FUNCIONÁRIO:" + funcionarioAC2.getCodigo());
                	System.out.println("NOME DO FUNCIONÁRIO:" + funcionarioAC2.getNome());
                	System.out.println("CARGO DO FUNCIONÁRIO:" + funcionarioAC2.getCargo());               	
                	System.out.printf("VENDAS REALIZADAS: %.2f\n" , funcionarioAC2.getVenda());
                	System.out.println("% DE COMISSÃO SOBRE AS VENDAS: " + funcionarioAC2.getComissao());
                	System.out.printf("COMISSÃO RECEBIDA: %.2f\n" , funcionarioAC2.pagamentoComissao());
                	System.out.printf("SALÁRIO BASE: %.2f\n" , funcionarioAC2.getSalarioBase());
                	System.out.printf("SALÁRIO TOTAL (BASE + COMISSÃO): %.2f\n" , funcionarioAC2.pagamentoComissionadoAssalariado());
                    break;
                case "0":
                    System.out.println("FECHANDO O PROGRAMA !");
                    System.exit(0);
                    break;
                default:
                    System.out.println("OPÇÃO INVALIDA !\n");
            }
        } while (opcao != "0");
        scanner.close();
    }
}
