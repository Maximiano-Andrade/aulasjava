package empresa;

public class Aluno {
	String name;
	int matricula;
	double desconto;
	Curso curso;
	
	public Aluno(String name, int matricula, double desconto, Curso curso) {
		this.name = name;
		this.matricula = matricula;
		this.desconto = desconto;
		this.curso = curso;
	}

	void info() {
		System.out.println("Name Aluno: "+ name);
		System.out.println("Matricula Aluno: "+ matricula);
		System.out.println("Desconto Aluno: "+ desconto);
		curso.info();
	}
	
	double pagamento() {
		return curso.mensalidade * (1 - desconto);
	}
	
}
