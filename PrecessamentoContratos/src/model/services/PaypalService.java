package model.services;

public class PaypalService implements OnlinePaymentService{
	
	@Override
	public Double  paymentFee(Double amount) {
		Double resutl = amount * 0.02;
		return resutl;
	}
	
	@Override 
	public Double interest(Double amount, Integer months) {
		Double result = (amount * (0.01 * months));
		return result;
	}
}