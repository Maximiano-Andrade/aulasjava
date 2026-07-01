package model.entities;

import model.exceptions.ContaException;

public class Conta {
	private Integer number;
	private String holger;
	private Double balance;
	private Double withdrawLimit;
	
	
	public Conta(Integer number, String holger, Double balance, Double withdrawLimit) {
		this.number = number;
		this.holger = holger;
		this.balance = balance;
		this.withdrawLimit = withdrawLimit;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public String getHolger() {
		return holger;
	}

	public void setHolger(String holger) {
		this.holger = holger;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public Double getWithdrawLimit() {
		return withdrawLimit;
	}
	
	public void deposit(Double amount) {
		this.balance = amount;
	}
	
	public void withdraw(Double amount) throws ContaException {
		if(amount < 0) {
			throw new ContaException("The value must be greater than 0.");
		}
		
		if(amount > this.withdrawLimit) {
			throw new ContaException("The amount exceeds withdraw limit");
		}
		if(amount > this.balance) {
			throw new ContaException("Not enough balance");
		}
		
		
		this.balance = this.balance - amount;
	}
}
