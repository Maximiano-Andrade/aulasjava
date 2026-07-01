package entities;

public class ImportedProduct extends Product {
	
	private Double constomsFee;

	public ImportedProduct(String name, Double price, Double constomsFee) {
		super(name, price);
		this.constomsFee = constomsFee;
	}
	
	
	
	public Double getConstomsFee() {
		return constomsFee;
	}



	public void setConstomsFee(Double constomsFee) {
		this.constomsFee = constomsFee;
	}



	@Override
	public String priceTag(){
		return super.getName() + " $ " +totalPrice() + " (Costoms fee: $ "+ constomsFee + ")";
		}
	
	
	public Double totalPrice() {
		return super.getPrice() + constomsFee;
	}
	
}
