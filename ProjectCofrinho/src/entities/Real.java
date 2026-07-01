package entities;

public class Real extends Moeda {

	public Real(double valor) {
		super(valor);
	}

	@Override
	String info() {
		return "Real = " + valor;
	}

	@Override
	double converter() {
		return valor * 1;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		return true;
	}
}
