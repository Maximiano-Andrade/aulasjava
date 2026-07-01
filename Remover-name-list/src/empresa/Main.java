package empresa;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<String> names = new ArrayList<>();
		names.add("Maria");
		names.add("Jose");
		names.add("Matheus");
		names.add("Vitor");
		
		System.out.print(names.isEmpty());
		
		
		
//		System.out.print("Digite o nome para ser removidor: ");
//		String name = sc.next();
//		
//		System.out.println(names);
//		
//		    if(names.contains(name)) {
//		    	names.remove(name);
//		    	System.out.println("Existir");
//		    	System.out.print(names);
//		    } else {
//		    	System.out.print("Não existe");
//		    }
		
		sc.close();
		
	}

}
