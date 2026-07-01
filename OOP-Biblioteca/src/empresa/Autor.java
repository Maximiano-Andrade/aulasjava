package empresa;

public class Autor {
	
	private String name;
	private String nacionalidade;
	private String email;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNacionalidade() {
		return nacionalidade;
	}
	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public Autor(String name, String nacionalidade, String email) {
		this.name = name;
		this.nacionalidade = nacionalidade;
		this.email = email;
	}

	void info() {
		System.out.println("Name Autor: " + name);
		System.out.println("Nacionalidade: " + nacionalidade);
		System.out.println("Email: " + email);
	}
	
}
