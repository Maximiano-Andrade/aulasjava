package entities;

public class PessoaFisica extends Pessoa {
	private Double GastoSaude;

	public PessoaFisica(String name, Double rendaAnual, Double gastoSaude) {
		super(name, rendaAnual);
		setGastoSaude(gastoSaude);
	}

	public Double getGastoSaude() {
		return GastoSaude;
	}

	public void setGastoSaude(Double gastoSaude) {
		GastoSaude = gastoSaude;
	}

	@Override
	public Double ImpostoPago() {
		Double pagor = 0.0;
		
		if (super.getRendaAnual() < 20000.00) {
			pagor = (super.getRendaAnual() * 0.15) - (getGastoSaude() * 0.50);
						
		} else if (super.getRendaAnual() >= 20000.00) {
			pagor = (super.getRendaAnual() * 0.25) - (getGastoSaude() * 0.50);
			
		}

		return pagor;
		
	}
}
