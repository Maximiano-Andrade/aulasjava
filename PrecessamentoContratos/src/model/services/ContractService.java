package model.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.entities.Contract;
import model.entities.Installments;

public class ContractService {
	List<Installments> pacelas = new ArrayList<Installments>(); 
	OnlinePaymentService service = new PaypalService();
	
	public void processContract(Contract contrsact, Integer months) {
		
		Double veluePacelas = contrsact.getTotalValue() / months;
		
		for(int i = 1; i <= months; i++) {
			
			double interest = service.interest(veluePacelas, i);
			double velueWithInterest = veluePacelas + interest;
			
			double paymentFee = service.paymentFee(velueWithInterest);
			double velueWithPaymentFeeWithInterest = velueWithInterest + paymentFee;
			
			LocalDate date = contrsact.getDate().plusMonths(i);
			
			pacelas.add(new Installments(date, velueWithPaymentFeeWithInterest)); 
		}
		
		for(Installments pacela: pacelas) {
			System.out.println(pacela.getDouDate()+ " " + pacela.getAmount());
		}
		
	}
}
