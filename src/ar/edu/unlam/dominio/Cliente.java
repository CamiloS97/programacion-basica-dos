package ar.edu.unlam.dominio;

import java.util.Objects;

public class Cliente {
	
	private Integer dni;
	private String string;
	
	public Cliente(Integer dni, String string) {
		this.dni=dni;
		this.string=string;
	}

	public Cliente(Integer dni2) {
		this.dni=dni2;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dni, string);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(dni, other.dni) && Objects.equals(string, other.string);
	}

	public Integer getDni() {
		return this.dni;
	}



	

}
