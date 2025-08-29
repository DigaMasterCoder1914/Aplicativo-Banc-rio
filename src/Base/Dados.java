package Base;

public class Dados {

	private String nome;
	private long id;
	protected double DinheiroNaConta;

	public Dados(String nome, long id, double DinheiroNaConta) {

		if (DinheiroNaConta > 0) {
			this.DinheiroNaConta = DinheiroNaConta;

		}

		this.nome = nome;
		this.id = id;

	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public double getDinheiroNaConta() {
		return DinheiroNaConta;
	}

}
