package entities;

import java.util.ArrayList;

public class Cofrinho {

	private ArrayList<Moeda> listMoeda = new ArrayList<Moeda>();

	public void adicionar(Moeda moeda) {
		listMoeda.add(moeda);
	}

	public void remover(Moeda moeda) {
		listMoeda.remove(moeda);
	}

	public void listagemMoedas() {
		System.out.println("---- Lista ----");
		for (Moeda moeda : listMoeda) {
			System.out.println(moeda.info());
		}
		System.out.println();
	}

	public void totalConvertido() {
		System.out.println("---- Total Convertido ----");
		double totalConve = 0;
		for (Moeda moeda : listMoeda) {
			totalConve = totalConve + moeda.converter();
		}
		System.out.println("Total = " + totalConve);
		System.out.println();
	}

}
