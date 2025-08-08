package atividadeN1exc1;

public class FuncionarioComissionado extends Funcionario {
	private double venda;
	private double comissao;

	public FuncionarioComissionado(int codigo, String nome, String cargo, double venda, double comissao) {
		super(codigo, nome, cargo);
		this.venda = venda;
		this.comissao = comissao;
	}
	
	public double getVenda() {
		return venda;
	}
	
	public double getComissao() {
		return comissao;
	}
	
	public double pagamentoComissao() {
		double pagamentoComissao = getVenda() * ( getComissao() / 100.0 );
		return pagamentoComissao;
	}
}
