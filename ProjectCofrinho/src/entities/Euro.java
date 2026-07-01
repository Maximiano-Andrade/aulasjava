package entities;

public class Euro extends Moeda {

	public Euro(double valor) {
		super(valor);
	}

	@Override
	String info() {
		return "Euro = " + valor;
	}

	@Override
	double converter() {
		return valor * 6.30;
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
