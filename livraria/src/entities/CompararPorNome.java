package entities;

import java.util.Comparator;

import br.com.casadocodigo.livraria.produtos.Livro;

public class CompararPorNome implements Comparator<Livro> {
	
	@Override
	public int compare(Livro l1, Livro l2) {
		return l1.getName().compareTo(l2.getName());
	}
}