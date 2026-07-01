package aplication;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import model.entities.Contract;
import model.services.ContractService;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entre os dados do contrato:");
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.print("Numero: ");
		Integer number = sc.nextInt();
		
		sc.nextLine();
		System.out.print("Data (dd/MM/yyyy): ");
		LocalDate date = LocalDate.parse(sc.nextLine(), dtf);
		
		System.out.print("Valor do contrato: ");
		Double value = sc.nextDouble();
		
		System.out.print("Entre com o numero de parcelas: ");
		Integer parcelas = sc.nextInt();
		
		Contract contract = new Contract(number, date, value);
		
		ContractService service = new ContractService();
		
		service.processContract(contract, parcelas);
		
		
		sc.close();

	}

}
