package entities;

import java.util.ArrayList;
import java.util.List;

import br.com.casadocodigo.livraria.produtos.Produto;

public class CarrinhoDeCompras {

	private double total;
	private List<Produto> produtos;
	
	public CarrinhoDeCompras(){
		this.produtos = new ArrayList<Produto>();
	}

	public void adicionar(Produto produto) {
		this.produtos.add(produto);
	}

	public void remove(Produto produto) {
		this.produtos.remove(produto);
	}
	
	public List<Produto> getProdutos(){
		return produtos;
	}
	
	public double getTotal() {
		return total;
	}

	
}
