package empresa;

import java.util.InputMismatchException;
import java.util.Scanner;
import entities.Cofrinho;
import entities.Dolar;
import entities.Euro;
import entities.Moeda;
import entities.Real;

public class Principal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean inicior = false;
		Cofrinho cofrinho = new Cofrinho();
		Moeda moeda = null;

		// Este while mostra todas as opções do menu e as funções do programa;
		// ele só é encerrado quando o usuário escolhe a opção de encerrar.
		while (!inicior) {
			System.out.println("----MENU----");
			System.out.println("1 - Adicionar Moeda");
			System.out.println("2 - Remover Moeda");
			System.out.println("3 - Listar Moedas");
			System.out.println("4 - Calcular total convertido para Real?: ");
			System.out.println("5 - Encerrar");
			System.out.println();
			int number = 0;

			// Este try/catch trata para que a entrada do valor da variável number seja
			// somente um inteiro.
			try {
				System.out.print("Escolha uma opcoes: ");
				number = sc.nextInt();
				System.out.println();
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println();
				System.err.println("Numero Invalido! " + e);
				System.out.println();
				continue;
			}
			;

			// Este switch recebe a variável number, que contém a opção escolhida no menu.
			switch (number) {
			
			// Este case adiciona objeto em uma Lista Genérica de Objetos.
			case 1:
				boolean m = false;
				System.out.println("---- ADICIONAR ----");
				while (!m) {
					System.out.println("1 - Real");
					System.out.println("2 - Euro");
					System.out.println("3 - Dolar");
					System.out.println();
					
					// Este try/catch faz o tratamento de erro caso o usuário digite algo errado.
					try {
						System.out.print("Qual vai adicionar? ");
						int AD = sc.nextInt();
						if (AD == 1) {
							System.out.println();
							System.out.print("Digite o valor: ");
							double valor = sc.nextDouble();
							moeda = new Real(valor);
						}

						if (AD == 2) {
							System.out.println();
							System.out.print("Digite o valor: ");
							double valor = sc.nextDouble();
							moeda = new Euro(valor);
						}

						if (AD == 3) {
							System.out.println();
							System.out.print("Digite o valor: ");
							double valor = sc.nextDouble();
							moeda = new Dolar(valor);
						}

						cofrinho.adicionar(moeda);
						m = true;

					} catch (InputMismatchException e) {
						System.out.println();
						System.err.println("Invalida! " + e);
						sc.nextLine();
						System.out.println();
					}
				}

				break;
				
			// Este case remove da Lista Genérica de Objetos um objeto informado pelo usuário.
			case 2:
				boolean rem = false;
				System.out.println("---- Remove ----");
				
				while (!rem) {
					System.out.println("1 - Real");
					System.out.println("2 - Euro");
					System.out.println("3 - Dolar");
					System.out.println();
					
					//Este try/catch faz o tratamento de erro caso o usuário digite algo errado.
					try {
						System.out.print("Qual vai REMOVER? ");
						int AD = sc.nextInt();
						moeda = null;
		
						if (AD == 1) {
							System.out.println();
							System.out.print("Digite o valor: ");
							double valor = sc.nextDouble();
							moeda = new Real(valor);
						}
						if (AD == 2) {
							System.out.println();
							System.out.print("Digite o valor: ");
							double valor = sc.nextDouble();
							moeda = new Euro(valor);
						}
						if (AD == 3) {
							System.out.println();
							System.out.println("Digite o valor: ");
							double valor = sc.nextDouble();
							moeda = new Dolar(valor);
						}

						cofrinho.remover(moeda);
						rem = true;
						System.out.println();
		
					} catch (Exception e) {
						System.out.println();
						System.err.println("Valor Invalido " + e);
						System.out.println();
						sc.nextLine();
					}
				}
				break;
			
			// Este case chama uma função da classe Cofrinho para listar os objetos dentro de uma lista.
			case 3:
				cofrinho.listagemMoedas();
				break;
				
			// Este case converte todas as moedas que existem na lista para real e realiza a soma.
			case 4:
				cofrinho.totalConvertido();
				break;
				
			// Este case encerra o loop para fechar o programa.
			case 5:
				inicior = true;
				break;
			default:
				System.out.println("Escolha uma Opcoes do menu!");
				System.out.println();
				break;
			}
		}
		
		sc.close();
	}

}
