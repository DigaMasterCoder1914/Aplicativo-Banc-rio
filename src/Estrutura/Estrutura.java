package Estrutura;

import java.util.Scanner;

import Base.Dados;
import Base.Operações;
import Menu.menu;

public class Estrutura {

	Dados dados = new Dados("Diogo", 156765367, 00.00);

	Operações operações = new Operações(dados);

	menu Menu = new menu(operações);

	boolean continua = false;

	Scanner input = new Scanner(System.in);
	String reposta = "";

	public void algoMais() {

		System.out.print("\nAinda deseja realizar mais alguma operação?\n");
		reposta = input.next();

		if (reposta.equalsIgnoreCase("SIM")) {

			continua = true;

		} else {

			continua = false;

		}

	}

	public void Rodando() {

		do {

			Menu.pergunta();
			Menu.rodaMenu();
			algoMais();

		} while (continua == true);
	}

}
