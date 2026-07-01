import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Quartos[] quartos = new Quartos[10];

		System.out.print("How many rooms will be rented? ");
		int guys = sc.nextInt();

		for (int i = 0; i < guys; i++) {
			System.out.println();
			sc.nextLine();
			System.out.println("Rent #" + (i + 1));
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.nextLine();
			System.out.print("Room: ");
			int room = sc.nextInt();
			sc.hasNextLine();

			for (int guy = 0; guy < quartos.length; guy++) {
				if (room == guy) {
					quartos[guy] = new Quartos(name, email, room);
				}
			}

			

		}

		System.out.println("Busy rooms:");
		for (Quartos quarto : quartos) {
			if (quarto != null) {
				quarto.info();
			}
		}

		sc.close();
	}

}
