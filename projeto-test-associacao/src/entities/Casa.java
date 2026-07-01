package entities;

import java.util.ArrayList;
import java.util.List;

public class Casa {
	private List<Comodo> comodos;
	
	public Casa() {
	    this.comodos = new ArrayList<>();	
	}

	public void listarComodos() {
		System.out.println("Cômodos da casa: ");
		for(Comodo c : comodos) {
			System.out.println("- "+ c.getNome());
		}
	}
	
	public void add(String name) {
		this.comodos.add(new Comodo(name));
	}
	
}
