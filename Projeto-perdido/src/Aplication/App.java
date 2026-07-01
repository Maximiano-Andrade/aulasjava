package Aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.unem.OrderStatus;

public class App {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.println("Enter cliente data:");
		System.out.print("Name: ");
		String name = sc.nextLine();
		
		System.out.print("Email: ");
		String email = sc.nextLine();
		
		System.out.print("Birth date (DD/MM/YYYY): ");
		Date date = sdf.parse(sc.next()); 
		
		Client client = new Client(name, email, date);
		
		System.out.println("Enter order data:");
		System.out.print("Status: "); 
		OrderStatus status = OrderStatus.valueOf(sc.next());
		
		Order order = new Order(new Date(), status, client);
		
		System.out.print("How many items to this order? ");
		Integer items = sc.nextInt();

		
		for(int i =0; i < items; i++) {
			System.out.println("Enter "+(i+1)+" item data:");
			sc.nextLine();
			System.out.print("Product name: ");
			String nome = sc.nextLine();
			
			System.out.print("Product price: ");
			Double price = sc.nextDouble();
			
			System.out.print("Quantity: ");
			Integer quantity = sc.nextInt();
			
			OrderItem orderItem = new OrderItem(quantity, price, new Product(nome, price));
			
			order.addItem(orderItem);
			
		}
		
		System.out.println();
		System.out.println(order.toString());

		
		
		sc.close();

	}

}
