package aplication;

import entities.Calculadora;
import entities.Casa;

public class app {

	public static void main(String[] args) {
		
		Calculadora cal = new Calculadora();
		
		
		System.out.println(cal.soma(1.5, 3.6));
		System.out.println(cal.soma(1, 3));
		
	}
}
