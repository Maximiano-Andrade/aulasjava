package principal;

import java.util.Scanner;
import entities.Pessoa;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Quantas pessoa vão ser: ");
		int N = sc.nextInt();

		Pessoa[] pessoas = new Pessoa[N];

		for (int i = 0; i < N; i++) {

			System.out.println("Dados de " + (i + 1) + "a pessoa");
			System.out.print("Nome: ");
			String name = sc.next();
			System.out.print("Idade: ");
			int idade = sc.nextInt();
			System.out.print("Altura: ");
			double altura = sc.nextDouble();

			pessoas[i] = new Pessoa(name, idade, altura);
		}

		double somaTotal = 0.0;
		for (int i = 0; i < N; i++) {
			somaTotal = somaTotal + pessoas[i].getAltura();
		}

		double mediaAltura = somaTotal / N;
		System.out.printf("Altura média: %.2f%n", mediaAltura);

		int somaIdade = 0;
		int Idade16 = 0;

		for (int i = 0; i < N; i++) {
			somaIdade = somaIdade + pessoas[i].getIdade();
			if (pessoas[i].getIdade() < 16) {
				Idade16 += 1;
			}
		}

		double mediaIdade = (double) Idade16 / N * 100;
		System.out.printf("Pessoa com 16 anos %.1f%%%n", mediaIdade);
		for (int i = 0; i < N; i++) {
			if (pessoas[i].getIdade() < 16) {
				System.out.println(pessoas[i].getName());
			}
		}

		sc.close();
	}

}
