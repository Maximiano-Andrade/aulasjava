package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import entities.Locacao;

public class App {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:MM");
		
		System.out.println("Enter rental date");
		
		System.out.print("Car model: ");
		String model = sc.nextLine();
		
		System.out.print("Pickup (dd/MM/yyyy hh:ss): ");
		Date datePickup = sdf.parse(sc.nextLine());
		
		System.out.print("Return (dd/MM/yyyy hh:ss): ");
		Date dateReturn = sdf.parse(sc.nextLine());
		
		System.out.print("Enter price per hour: ");
		Double priceHour = sc.nextDouble();
		
		System.out.print("Enter price per day: ");
		Double priceDay = sc.nextDouble();
		
		Locacao locacao = new Locacao(model, datePickup, dateReturn, priceHour, priceDay);
		
		System.out.println("INVOICE:");
		System.out.println();
		
		
		sc.close();

	}

}
