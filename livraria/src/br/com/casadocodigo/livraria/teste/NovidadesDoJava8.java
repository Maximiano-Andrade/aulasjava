package br.com.casadocodigo.livraria.teste;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import br.com.casadocodigo.livraria.Autor;
import br.com.casadocodigo.livraria.produtos.Livro;
import br.com.casadocodigo.livraria.produtos.LivroFisico;
import entities.CompararPorNome;

public class NovidadesDoJava8 {

	public static void main(String[] args) {

		Autor autor = new Autor();
		autor.setName("Rodrigo Turini");

		Livro javao = new LivroFisico(autor);
		javao.setName("Java 0.0.");

		Livro javao8 = new LivroFisico(autor);
		javao8.setName("Java 8 na pratica");

		Livro ruby = new LivroFisico(autor);
		ruby.setName("Livro de ruby");

		List<Livro> livros = Arrays.asList(javao, javao8, ruby);
		
		// Utilizando o metodo stream para fazer filtros
		Stream<Livro> stream = livros.stream();
		
		for (Livro l: livros) {
			System.out.println(l.getName());
		}
		
		livros.stream().filter(l -> l.getName().contains("Java")).forEach(l -> System.out.println(l.getName()));
		
		
		
		
		
		//filtros
//		for (Livro l: livros) {
//			if(l.getName().contains("Java")) {
//				filtrados.add(l);
//			}
//		}
//
//		for(Livro livro: filtrados) {
//			System.out.println(livro.getName());
//		}
		
		//expressão lambda
//		livros.sort((Livro l1, Livro l2) -> {
//			return l1.getName().compareTo(l2.getName());
//		});
		
		
//		//expressão lambda simplificando 
//		livros.sort(
//			(l1, l2) -> l1.getName().compareTo(l2.getName())
//		);
		
		//Expressão lambda mais enxuta
		//livros.sort(comparing(Livro::getName));
		
		
//		default void sort(Comparator<? super E> c) {
//			Collections.sort(this, c);
//		};
		
		
		//método sort adicionador na List
		
//		livros.sort(new Comparator<Livro>() {
//			@Override
//			public int compare(Livro l1, Livro l2) {
//				return l1.getName().compareTo(l2.getName());
//			}
//		});
		
		//Classe anônimas e o lambda
		
//		Collections.sort(livros, new Comparator<Livro>() {
//			@Override
//			public int compare(Livro l1, Livro l2) {
//				return l1.getName().compareTo(l2.getName());
//			}
//		});
		
		//Collections.sort(livros, new CompararPorNome());

		
		//livros.forEach(l -> System.out.println(l.getName()));
		
//		for(Livro l: livros) {
//			System.out.println(l.getName());
//		}

	}

}
