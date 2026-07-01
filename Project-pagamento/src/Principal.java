import java.util.ArrayList;
import java.util.Scanner;
import entities.Pagamento;

import entities.PagamentoBoleto;
import entities.PagamentoCartaoCredito;
import entities.PagamentoPix;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Pagamento> FormaPagamento = new ArrayList<Pagamento>();
		boolean op = false;

		while (!op) {
			System.out.println("Opçoes:");
			System.out.println("1- cartao");
			System.out.println("2- boleto");
			System.out.println("3- pix");
			System.out.println();
			System.out.print("Ecolha forma de pagamanto: ");
			int forma = sc.nextInt();

			double valor;
			switch (forma) {
			case 1:
				System.out.print("Digite o valor: ");
				valor = sc.nextDouble();
				PagamentoCartaoCredito credito = new PagamentoCartaoCredito(valor);
				FormaPagamento.add(credito);
				credito.processarPagamento();
				op = true;
				break;
			case 2:
				System.out.print("Digite o valor: ");
				valor = sc.nextDouble();
				PagamentoBoleto Boleto = new PagamentoBoleto(valor);
				FormaPagamento.add(Boleto);
				op = true;
				break;
			case 3:
				System.out.print("Digite o valor: ");
				valor = sc.nextDouble();
				PagamentoPix Pix = new PagamentoPix(valor);
				FormaPagamento.add(Pix);
				
				op = true;
				break;
			}

		}
		
		sc.close();

	}

}
