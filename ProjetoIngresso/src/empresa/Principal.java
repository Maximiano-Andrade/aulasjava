package empresa;

public class Principal {

	public static void main(String[] args) {
		IngressoVip Iv = new IngressoVip("Rock in curitiba", 200, 100);
	    Iv.info();
	    
	    Ingresso ig = new Ingresso("Rock in Rio Pardo", 50);
	    
	    ig.info();
	
	}
	
}
