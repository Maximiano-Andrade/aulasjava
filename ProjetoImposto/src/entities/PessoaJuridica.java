package entities;

public class PessoaJuridica extends Pessoa {
	private Integer numberFuncionario;

	public PessoaJuridica(String name, Double rendaAnual, Integer numberFuncionario) {
		super(name, rendaAnual);
		this.setNumberFuncionario(numberFuncionario);
	}

	public Integer getNumberFuncionario() {
		return numberFuncionario;
	}

	public void setNumberFuncionario(Integer numberFuncionario) {
		this.numberFuncionario = numberFuncionario;
	}

	@Override
	public Double ImpostoPago() {
		Double pagor = 0.0;

		if (getNumberFuncionario() > 10) {
			pagor = (super.getRendaAnual() * 0.14);

		} else{
			pagor = (super.getRendaAnual() * 0.16);

		}

		return pagor;
	}

}
