package aplication;

import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrazilTaxService;
import model.services.RentalService;


public class App {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		
		System.out.println("Enter rental date");
		
		System.out.print("Car model: ");
		String model = sc.nextLine();
		
		System.out.print("Pickup (dd/MM/yyyy hh:mm): ");
		LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
		System.out.print("Return (dd/MM/yyyy hh:mm): ");
		LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);
		
		CarRental car = new CarRental(start, finish, new Vehicle(model));
		
		System.out.print("Enter price per hour: ");
		Double priceHour = sc.nextDouble();
		System.out.print("Enter price per day: ");
		Double priceDay = sc.nextDouble();
		
		RentalService rentalService = new RentalService(priceHour, priceDay, new BrazilTaxService());
		
		rentalService.processInvoice(car);
		
		System.out.println("INVOICE:");
		System.out.println("Basic Payment: "+ String.format("%.2f", car.getInvoice().getBasicPayment())) ;
		System.out.println("Tax: "+ String.format("%.2f", car.getInvoice().getTax()));
		System.out.println("Total Payment: "+ String.format("%.2f", car.getInvoice().getTotalPayment()));
		
		
		sc.close();

	}

}
