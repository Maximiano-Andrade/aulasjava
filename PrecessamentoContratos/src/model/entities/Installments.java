package model.entities;

import java.time.LocalDate;

public class Installments {
	private LocalDate douDate;
	private Double amount;
	
	public Installments(LocalDate douDate, Double amount) {
		this.douDate = douDate;
		this.amount = amount;
	}

	public LocalDate getDouDate() {
		return douDate;
	}

	public void setDouDate(LocalDate douDate) {
		this.douDate = douDate;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
}
