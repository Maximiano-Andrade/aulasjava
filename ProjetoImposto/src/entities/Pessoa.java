package entities;

public abstract class Pessoa {
	private String name;
	private Double rendaAnual;
	
	public Pessoa(String name, Double rendaAnual) {
		this.setName(name);
		this.setRendaAnual(rendaAnual);
	}
	

	public Double getRendaAnual() {
		return rendaAnual;
	}


	public void setRendaAnual(Double rendaAnual) {
		this.rendaAnual = rendaAnual;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
	
	
	public abstract Double ImpostoPago();

}
