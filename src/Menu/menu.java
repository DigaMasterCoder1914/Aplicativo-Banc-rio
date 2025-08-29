package Menu;

import java.util.Scanner;

import Base.Operações;

public class menu {

	Scanner input = new Scanner(System.in);

	String resposta = "";

	private Operações operar;

	boolean continua = true;

	public menu(Operações operar) {

		this.operar = operar;
	}

	public void pergunta() throws IllegalArgumentException {

		do {

			try {

				System.out.print("Qual operação deseja realizar?");
				resposta = input.next();
				if (!resposta.equalsIgnoreCase("Depositar") && !resposta.equalsIgnoreCase("Sacar")) {

					continua = true;
					throw new IllegalArgumentException("Argumento invalido!");

				} else {

					continua = false;

				}

			} catch (IllegalArgumentException e) {

				System.err.printf(e.getMessage());

			}

		} while (continua == true);

	}

	public void rodaMenu() {

		switch (resposta) {
		case "Depositar":
		case "depositar":
		case "DEPOSITAR":
			operar.defineValor();
			operar.Depositar();

			break;
		case "Sacar":
		case "SACAR":
		case "sacar":
			operar.defineValor();
			operar.Sacar();
			break;
		default:
			System.out.print("Operação invalida!");
			System.exit(1);

		}

	}

}
