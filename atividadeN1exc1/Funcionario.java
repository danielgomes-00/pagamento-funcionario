package atividadeN1exc1;

public abstract class Funcionario {
	private int codigo;
	private String nome;
	private String cargo;
	
	public Funcionario(int codigo, String nome, String cargo){
		this.codigo = codigo;
		this.nome = nome;
		this.cargo = cargo;
	}
	
	public int getCodigo() {
		return codigo;
	}
	
	public String getNome() {
		return nome;
	}
	
	public String getCargo() {
		return cargo;
	}
}
