package aplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		List<Employee> lists = new ArrayList<>();

		System.out.print("Enter the number of employees: ");
		Integer number = sc.nextInt();

		for (int i = 0; i < number; i++) {

			System.out.println("Employee #" + (i + 1) + " data:");
			System.out.print("Outsourced (y/n)? ");
			String sourced = sc.next();
			
			sc.nextLine();
			
			if (sourced.contains("n")) {
				System.out.print("Nome: ");
				String name = sc.nextLine();

				System.out.print("Hours: ");
				Integer hours = sc.nextInt();

				System.out.print("Value per hour: ");
				Double value = sc.nextDouble();

				lists.add(new Employee(name, hours, value));
			} else {
				System.out.print("Nome: ");
				String name = sc.nextLine();

				System.out.print("Hours: ");
				Integer hours = sc.nextInt();

				System.out.print("Value per hour: ");
				Double value = sc.nextDouble();

				System.out.print("Additional charge: ");
				Double add = sc.nextDouble();

				lists.add(new OutsourcedEmployee(name, hours, value, add));
			}
		}
		
		System.out.println();
		System.out.println("PAYMENTS: ");
		for(Employee e: lists) {
			System.out.println(e.getName() + " - " + e.pagamento());
		}

		sc.close();
	}

}
