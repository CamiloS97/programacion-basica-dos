package ar.edu.unlam.dominio;

import java.util.HashSet;

public class Clientela {
	
	private HashSet<Cliente> listaDeClientes;
	
	
	public void agregarCliente(Cliente cliente) {
		this.listaDeClientes.add(cliente);		
	}

}
