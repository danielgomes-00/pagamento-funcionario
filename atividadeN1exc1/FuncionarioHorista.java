package atividadeN1exc1;

public class FuncionarioHorista extends Funcionario {
	private double salarioFixo;
	private double horaTrabalhadas;

	public FuncionarioHorista(int codigo, String nome, String cargo, double salarioFixo, double horaTrabalhadas) {
		super(codigo, nome, cargo);
		this.salarioFixo = salarioFixo;
		this.horaTrabalhadas = horaTrabalhadas;
	}
	
	public double getSalarioFixo() {
		return salarioFixo;
	}
	
	public double gethoraTrabalhadas() {
		return horaTrabalhadas;
	}
	
	public double salarioHoraExtra() {
		double valorHora = getSalarioFixo() / 40; 
	    double salarioTotal = 0;
	    
	    if (gethoraTrabalhadas() <= 40) {
	        System.out.println("O FUNCIONÁRIO NÃO REALIZOU HORAS EXTRAS.");
	        salarioTotal = getSalarioFixo(); 
	    } else {  
	        double horaExtra = gethoraTrabalhadas() - 40;
	        double salarioHoraExtra = horaExtra * valorHora * 1.5;
	        System.out.printf("O funcionário cumpriu %.2f hrs extras essa semana, recebendo a mais %.2fR$%n", horaExtra, salarioHoraExtra);
	        salarioTotal = getSalarioFixo() + salarioHoraExtra; 
	    } 
	    return salarioTotal;
	}
}
