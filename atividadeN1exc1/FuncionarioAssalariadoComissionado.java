package atividadeN1exc1;

public class FuncionarioAssalariadoComissionado extends FuncionarioComissionado {
	private double salarioBase;

	public FuncionarioAssalariadoComissionado(int codigo, String nome, String cargo, double venda, double comissao, double salarioBase) {
		super(codigo, nome, cargo, venda, comissao);
		this.salarioBase = salarioBase;
	}
	
	public double getSalarioBase() {
		return salarioBase;
	}
	
	public double pagamentoComissionadoAssalariado() {
		double pagamentoComissionadoAssalariado = super.pagamentoComissao() + getSalarioBase();
		return pagamentoComissionadoAssalariado;
	}
}
