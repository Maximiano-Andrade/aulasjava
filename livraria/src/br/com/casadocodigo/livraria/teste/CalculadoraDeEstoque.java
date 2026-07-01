package br.com.casadocodigo.livraria.teste;

import java.util.List;

import br.com.casadocodigo.livraria.Autor;
import br.com.casadocodigo.livraria.produtos.Livro;
import br.com.casadocodigo.livraria.produtos.MiniLivro;
import br.com.casadocodigo.livraria.produtos.Produto;
import entities.CarrinhoDeCompras;

public class CalculadoraDeEstoque {

	public static void main(String[] args) {

//		try {
//			new java.io.FileInputStream("arquivo.txt");
//		} catch (FileNotFoundException e1) {
//			System.out.println("Arqui no exister"+ e1);
//		}

		Autor autor = new Autor();

		Livro livro = new MiniLivro(autor);
		livro.setName("Test-Driven Development");
		livro.setValor(59.90);

		CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

		carrinho.adicionar(livro);

		List<Produto> produtos = carrinho.getProdutos();

		for (Produto produto : produtos) {
			System.out.println("Total " + produto.getValor());
		}
	}

}
