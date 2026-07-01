package br.com.casadocodigo.livraria.produtos;

import br.com.casadocodigo.livraria.Autor;
import br.com.casadocodigo.livraria.exception.AutorNuloException;

public abstract class Livro implements Produto{
	
	private String name;
	private String descricao;
	private double valor;
	private String isbn;
	private Autor autor;
	
	public Livro(Autor autor) {
		if(autor == null) {
			throw new AutorNuloException(
					"O Autor do livro não pode ser nulo");
		}
		
		this.autor = autor;
		this.isbn = "000-00-00000-00-0";
	}
	
	public Livro() {
		
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	@Override
	public int compareTo(Produto outro) {
		return Double.compare(this.getValor(), outro.getValor());
//		if(this.getValor() < outro.getValor()) {
//			return -1;
//		}
//		if(this.getValor() > outro.getValor()) {
//			return 1;
//		}
//		return 0;
	}

	public void motraDetalher() {
		System.out.println("Mostrando detalhes do livro ");
		System.out.println("Name: " + name);
		System.out.println("Descrição: " + descricao);
		System.out.println("Valor: " + valor);
		System.out.println("Numero ISBN: " + isbn);
		System.out.println();
		if (this.temAutor()) {
			autor.mostrarDetalher();
		}

	}

	boolean temAutor() {
		return this.autor != null;
	}
	
}