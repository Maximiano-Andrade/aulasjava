package empresa;

public class Curso {
	String name;
	double mensalidade;
	
	public Curso(String name, double mensalidade) {
		this.name = name;
		this.mensalidade = mensalidade;
	}

	void info() {
		System.out.println("Nome Curso: "+name);
		System.out.println("Mensalidade Curso: "+ mensalidade);
	}

}
