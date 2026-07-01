package aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

public class Main {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);

		SimpleDateFormat stf = new SimpleDateFormat("dd/MM/yyyy");

		List<Product> lists = new ArrayList<>();

		System.out.print("Enter the number of products: ");
		Integer n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			System.out.println("Product #" + (i + 1) + " data:");
			System.out.print("Common used or imported (c/u/i)? ");
			char op = sc.next().charAt(0);
			
			sc.nextLine();
			
			System.out.print("Name: ");
			String name = sc.nextLine();
			
			System.out.print("Price: ");
			Double price = sc.nextDouble();

			if (op == 'c') {
				lists.add(new Product(name, price));
			} else if (op == 'i') {
				System.out.print("Customs fee: ");
				Double customs = sc.nextDouble();

				lists.add(new ImportedProduct(name, price, customs));

			} else {

				System.out.print("Manufacture date (DD/MM/YYYY): ");
				Date date = stf.parse(sc.next());
				lists.add(new UsedProduct(name, price, date));
			}

		}

		System.out.println("");
		System.out.println("PRICE TAGS: ");
		for (Product pro : lists) {
			System.out.println(pro.priceTag());
		}

		sc.close();

	}

}
