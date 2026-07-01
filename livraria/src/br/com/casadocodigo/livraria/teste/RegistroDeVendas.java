package br.com.casadocodigo.livraria.teste;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import br.com.casadocodigo.livraria.Autor;
import br.com.casadocodigo.livraria.produtos.Ebook;
import br.com.casadocodigo.livraria.produtos.LivroFisico;
import br.com.casadocodigo.livraria.produtos.Produto;

public class RegistroDeVendas {

	public static void main(String[] args) {
		
		Autor autor = new Autor();
		autor.setName("Pasto tupirani");

		LivroFisico Fisico = new LivroFisico(autor);
		Fisico.setName("Test-Driven Development");
		Fisico.setValor(59.90);
		
		Ebook ebook = new Ebook(autor);
		ebook.setName("Test-Driven Development");
		ebook.setValor(29.90);

		//CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

		//carrinho.adicionar(livro);

		List<Produto> produtos = Arrays.asList(Fisico, ebook);

		Collections.sort(produtos);
		
		for (Produto produto : produtos) {
			System.out.println("Total " + produto.getValor());
		}

	}

}
