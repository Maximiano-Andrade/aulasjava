package entities;

import java.util.Date;

public class Locacao {
	private String name;
	private Date retirada;
	private Date retorno;
	private Double priceHour;
	private Double priceDay;

	public Locacao(String name, Date retorno, Date retirada, Double priceHour, Double priceDay) {
		this.name = name;
		this.retirada = retirada;
		this.retorno = retorno;
		this.priceHour = priceHour;
		this.priceDay = priceDay;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getRetirada() {
		return retirada;
	}

	public void setRetirada(Date retirada) {
		this.retirada = retirada;
	}

	public Date getRetorno() {
		return retorno;
	}

	public void setRetorno(Date retorno) {
		this.retorno = retorno;
	}

	public Double getPriceHour() {
		return priceHour;
	}

	public void setPriceHour(Double priceHour) {
		this.priceHour = priceHour;
	}

	public Double getPriceDay() {
		return priceDay;
	}

	public void setPriceDay(Double priceDay) {
		this.priceDay = priceDay;
	}
	
}
