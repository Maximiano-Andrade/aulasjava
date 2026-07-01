package aplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import entidies.Funcionarios;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Funcionarios> ListFuncionarios = new ArrayList<>();

		System.out.print("How many employees will be registered? ");
		int number = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < number; i++) {
			System.out.println();
			System.out.println("Emplyoee #" + (i + 1) + ":");
			System.out.print("Id: ");
			Integer id = sc.nextInt();
			sc.nextLine();
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Salary: ");
			Double salary = sc.nextDouble();

			ListFuncionarios.add(new Funcionarios(id, name, salary));
		}

		System.out.println();
		System.out.print("Enter the employee ID that will have salary increase: ");
		Integer ID = sc.nextInt();

		boolean existe = false;
		for (Funcionarios f : ListFuncionarios) {
			if (Objects.equals(f.getId(), ID)) {
				existe = true;
				break;
			}
		}

		if (existe) {
			for (Funcionarios funcionario : ListFuncionarios) {
				if (Objects.equals(funcionario.getId(), ID)) {
					System.out.print("Enter the percentage: ");
					Double pocentagem = sc.nextDouble();
					funcionario.Pocentagem(pocentagem);
					System.out.println();
					break;
				}
			}
		} else {
			System.out.println("This id does not exist!");
			System.out.println();
		}

		System.out.println("List of employees:");
		for (Funcionarios funcionario : ListFuncionarios) {
			funcionario.info();
		}

		sc.close();
	}

}