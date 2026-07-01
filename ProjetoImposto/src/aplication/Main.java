package aplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Pessoa;
import entities.PessoaFisica;
import entities.PessoaJuridica;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Pessoa> listFuncionarios = new ArrayList<>();
		
		System.out.print("Enter the number of tax payers: ");
		Integer number = sc.nextInt();
		
		
		for(int i = 0; i < number; i++) {
			sc.nextLine();
			System.out.println("Tax payer #"+(i+1)+" data:");
			
			System.out.print("Individual or company (i/c)? ");
			Character op = sc.nextLine().charAt(0);
			
			System.out.print("Name: ");
			String name = sc.nextLine();
			
			System.out.print("Anual income: ");
			Double anual = sc.nextDouble();
			
			if(op.equals('i')) {
				System.out.print("Health expenditures: ");
				Double saude = sc.nextDouble();
				
				listFuncionarios.add(new PessoaFisica(name, anual, saude));
			} else {
				System.out.print("Number of employees: ");
				Integer quantidy =  sc.nextInt();
				
				listFuncionarios.add(new PessoaJuridica(name, anual, quantidy));
			}
		}
		
		System.out.println();
		System.out.println("TAXES PAID");
		Double total = 0.0;
		for(Pessoa p: listFuncionarios) {
			System.out.printf("%s: $ %.2f%n", p.getName(), p.ImpostoPago());
			total += p.ImpostoPago();
		}
		
		System.out.println();
		System.out.println("TOTAL TAXES: $ "+total);
		
		sc.close();

	}

}
