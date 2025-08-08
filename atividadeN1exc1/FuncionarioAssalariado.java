package atividadeN1exc1;

public class FuncionarioAssalariado extends Funcionario {
	private double salarioFixo;

	public FuncionarioAssalariado(int codigo, String nome, String cargo, double salarioFixo) {
		super(codigo, nome, cargo);
		this.salarioFixo = salarioFixo;
	}
	
	public double getSalarioFixo() {
		return salarioFixo;
	}
}
