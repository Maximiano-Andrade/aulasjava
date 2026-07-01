package exemploVete;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x = 5;
		
		int[] vet = new int[x];
		
		for(int i = 0; i < vet.length; i++) {
			vet[i] = sc.nextInt();
		}
		
		
		for(int i = 0; i < vet.length; i++) {
			System.out.print(vet[i]+" ");
		}
		
		sc.close();
	}

}
