package aplication;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int m = sc.nextInt();
		int n = sc.nextInt();
		
		int[][] matriz = new int[m][n];
		
		for(int i = 0; i < matriz.length; i++ ) {
			for(int l = 0; l < matriz[i].length; l++) {
				matriz[i][l] = sc.nextInt();
			}
		}
		
		int x = sc.nextInt();
		
		for(int i = 0; i < matriz.length; i++ ) {
			for(int l = 0; l < matriz[i].length; l++) {
				
				if(matriz[i][l] == x) {
					System.out.println("Position "+i+","+l+":");
					if (l > 0) {
						System.out.println("Left: " + matriz[i][l-1]);
					}
					
					if (i > 0) {
						System.out.println("Up: " + matriz[i-1][l]);
					}
					
					if (l < matriz[i].length-1) {
						System.out.println("Right: " + matriz[i][l+1]);
					}
					
					if (i < matriz.length-1) {
						System.out.println("Down: " + matriz[i+1][l]);
					}
					
					
				}
				
				
				
				
			}
			
		}
		
		sc.close();

	}

}
