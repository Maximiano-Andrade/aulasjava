package empresa;

public class Nota {
	private double Nota1;
	private double Nota2;
	private int Faltas;

	public double getNota1() {
		return Nota1;
	}

	public void setNota1(double nota1) {
		Nota1 = nota1;
	}

	public double getNota2() {
		return Nota2;
	}

	public void setNota2(double nota2) {
		Nota2 = nota2;
	}

	public int getFaltas() {
		return Faltas;
	}

	public void setFaltas(int faltas) {
		Faltas = faltas;
	}

	void resultado() {
		double media = (Nota1 + Nota2) / 2;

		System.out.println("Media: " + media);

		if (Faltas > 7) {
			System.out.println("Reprovado por faltas!!");
		}

		else {

			if (media < 4) {
				System.out.println("Reprovado!!");
			}

			else if (media < 7) {
				System.out.println("Exame Final!!");
			}

			else {
				System.out.println("Aprovado!!");
			}
		}
	}

}
