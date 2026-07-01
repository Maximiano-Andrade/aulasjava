package entities;

public class PagamentoBoleto extends Pagamento{
	
	public PagamentoBoleto(double valor) {
		super(valor);
	}

	@Override
	public void processarPagamento() {
		System.out.printf("Pagamento de R$%.2f realizado com Boleto Bancário", super.getValor());
	}
}