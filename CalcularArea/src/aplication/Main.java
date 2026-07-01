package aplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entitties.Circle;
import entitties.Rectangle;
import entitties.Shape;
import entitties.enums.Color;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Shape> lists = new ArrayList<>();

		System.out.print("Enter the number of shaper: ");
		Integer number = sc.nextInt();

		for (int i = 0; i < number; i++) {
			System.out.println("Shaper #" + (1 + i) + " data:");
			sc.nextLine();
			System.out.print("Rectangle or Circle (r/c)? ");
			Character op = sc.nextLine().charAt(0);
			System.out.print("Color (BLACK/BLUE/RED): ");
			String color = sc.nextLine();

			if (op == 'r') {
				System.out.print("Width: ");
				Double width = sc.nextDouble();
				System.out.print("Height: ");
				Double height = sc.nextDouble();
				lists.add(new Rectangle(Color.valueOf(color), width, height));
			}

			if (op == 'c') {
				System.out.print("Radius:");
				Double radius = sc.nextDouble();
				lists.add(new Circle(Color.valueOf(color), radius));
			}

		}

		System.out.println();
		System.out.println("SHAPE AREAS");
		for (Shape cal : lists) {
			System.out.println(String.format("%.2f", cal.area()));
		}

		sc.close();

	}

}
