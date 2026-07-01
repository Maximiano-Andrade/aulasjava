package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Pessoa> Pessoas = new ArrayList<Pessoa>();

		int qtdP = 3;

		for (int i = 0; i < qtdP; i++) {

			System.out.print("Digiter o nome: ");
			String name = sc.next();
			System.out.print("Digiter a idade: ");
			int idade = sc.nextInt();

			Pessoas.add(new Pessoa(name, idade));
			
		}

		for(int i = 0; i < Pessoas.size(); i++) {
			System.out.println("Nome: "+Pessoas.get(i).getName());
			System.out.println("Idade: "+Pessoas.get(i).getIdade());
		}
		
		sc.close();
	}

}
