package entities;

public class PagamentoCartaoCredito extends Pagamento{

	public PagamentoCartaoCredito(double valor) {
		super(valor);
	}

	@Override
	public void processarPagamento() {
		System.out.printf("Pagamento de R$%.2f realizado com Cartão de Crédito", super.getValor());
	}
}