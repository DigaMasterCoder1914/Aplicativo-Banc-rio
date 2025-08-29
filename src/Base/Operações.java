package Base;

import java.util.Scanner;

public class Operações {

	Scanner recebe = new Scanner(System.in);
	private Dados operations;
	private static float valor;

	public Operações(Dados operations) {

		this.operations = operations;
	}

	public void defineValor() {

		System.out.print("Qual valor deseja usar na operação?");
		valor = recebe.nextFloat();

	}

	public void Depositar() {

		operations.DinheiroNaConta += valor;
		System.out.printf("O valor na sua conta agora é de %.2f", operations.getDinheiroNaConta());

	}

	public void Sacar() {

		if (valor > operations.DinheiroNaConta) {
			System.out.printf("Voce não possui o valor especificado!");

			System.exit(1);

		}

		operations.DinheiroNaConta -= valor;
		System.out.printf("O valor na sua conta agora é de %.2f", operations.getDinheiroNaConta());
	}

}
