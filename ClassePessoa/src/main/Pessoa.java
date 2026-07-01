package main;

public class Pessoa {
	String name;
	int idade;	
	
	public Pessoa(String name, int idade) {
		this.name = name;
		this.idade = idade;
	}

	public String getName() {
		return name;
	}

	public int getIdade() {
		return idade;
	}
	
}
