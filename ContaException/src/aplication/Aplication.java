package aplication;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.entities.Conta;
import model.exceptions.ContaException;

public class Aplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter account data");
			System.out.print("Number: ");
			int number = sc.nextInt();
			sc.nextLine();
			System.out.print("Holder: ");
			String holder = sc.nextLine();
			System.out.print("Initial balance: ");
			Double balece = sc.nextDouble();
			System.out.print("Withdraw limit: ");
			Double limit = sc.nextDouble();

			Conta conta = new Conta(number, holder, balece, limit);

			System.out.println();

			System.out.print("Enter amount for withdraw: ");
			double amout = sc.nextDouble();
			conta.withdraw(amout);
			System.out.printf("New balance: %.2f", conta.getBalance());

		} 
		catch (InputMismatchException e) {
			System.out.println("Enter with number: " + e);
		} 
		catch (ContaException e) {
			System.out.println("Withdraw error: " + e.getMessage());
		} 
		catch (Exception e) {
			System.out.println("unexpected error: " + e);
		}

		sc.close();
	}

}
