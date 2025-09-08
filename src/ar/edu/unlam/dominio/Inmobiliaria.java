package ar.edu.unlam.dominio;

import java.util.ArrayList;
import java.util.HashSet;


public class Inmobiliaria {
	
	private ArrayList <Propiedad> propiedadesCargadas = new ArrayList<>();
	private HashSet<Cliente> listaDeClientes = new HashSet<>();
	
	public Inmobiliaria() {		 
	 }

	
	public void cargar(Propiedad propiedad) {
		this.propiedadesCargadas.add(propiedad);
	}
	
	public Integer getTotalPropiedades() {		
		return propiedadesCargadas.size();
	}


	public Propiedad buscar(Long id) {
		
		for(Propiedad propiedad: this.propiedadesCargadas) {
			if(id.equals(propiedad.getId())) {
				return propiedad;
			}
		}
		
		return null;
				
	}


	public void modificar(Long id, Propiedad otraPropiedad) {
		
		for(Propiedad propiedad: this.propiedadesCargadas) {
			if(id.equals(propiedad.getId())) {
				this.propiedadesCargadas.set(this.propiedadesCargadas.indexOf(propiedad),otraPropiedad);
			}
		}	
	}


	public boolean agregarCliente(Cliente cliente2) {
		 boolean anda=this.listaDeClientes.add(cliente2);
		 return anda;
	}


	public ArrayList<Propiedad> buscarPrecio(Double max, Double min) {
		ArrayList <Propiedad> propiedadesFiltradas = new ArrayList<>();
		//propiedadesFiltradas.clear();
		for(Propiedad propiedad:this.propiedadesCargadas) {
			if(propiedad.getPrecio()>min&&propiedad.getPrecio()<max) {
				System.out.println(propiedad.getPrecio());
				propiedadesFiltradas.add(propiedad);
				
			}
		}
		return propiedadesFiltradas;
	}


	public ArrayList<Propiedad> buscarCiudad(String ciudad) {
		ArrayList <Propiedad> propiedadesFiltradas = new ArrayList<>();
		//propiedadesFiltradas.clear();
		for(Propiedad propiedad:this.propiedadesCargadas) {
			if(propiedad.getCiudad()==ciudad) {
				propiedadesFiltradas.add(propiedad);
				
			}
		}
		return propiedadesFiltradas;
	}


	
	

}
