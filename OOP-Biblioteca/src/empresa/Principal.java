package empresa;

public class Principal {

	public static void main(String[] args) {
	
		LivroDigital livro = new LivroDigital("Senhor dos aneis", 
				new Autor("Tolkien", "Britanico", "tolkien@email.com"), 
				"Aventura", 5, 10000, 3500);

		livro.info();
		
	}

}
