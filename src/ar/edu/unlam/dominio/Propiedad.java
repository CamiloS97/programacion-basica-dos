package ar.edu.unlam.dominio;

import java.util.Objects;

public class Propiedad {
	
	private Double precio;
	private Long id;
	private Cliente dueño;
	private String ciudad;
	
	public Propiedad() {
		
	}

	public Propiedad(Double precio) {
		this.precio=precio;
	}

	public Propiedad(Long id, Double precio) {
		this.precio=precio;
		this.id=id;
	}

	public Propiedad(Long id, Double precio, Cliente dueño) {
		this.precio=precio;
		this.id=id;
		this.dueño=dueño;
	}

	public Propiedad(long id, Double precio, Cliente dueño, String ciudad) {
		this.precio=precio;
		this.id=id;
		this.dueño=dueño;
		this.ciudad=ciudad;
	}

	public Double getPrecio() {
		return this.precio;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, precio);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Propiedad other = (Propiedad) obj;
		return Objects.equals(id, other.id) && Objects.equals(precio, other.precio);
	}

	public Object getId() {
		return this.id;
	}

	public Cliente getDueño() {
		// TODO Auto-generated method stub
		return this.dueño;
	}

	public void vender(Cliente otroCliente) {
		this.dueño=otroCliente;
		
	}

	public String getCiudad() {
		// TODO Auto-generated method stub
		return this.ciudad;
	}
	
	

}
