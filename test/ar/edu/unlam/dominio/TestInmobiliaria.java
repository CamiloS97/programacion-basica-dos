package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Test;

public class TestInmobiliaria {
	
	@Test
	public void dadoQueNoTengoUnaPropiedadEntoncesAlCrearlaObtengoSuValor(){
		Double precio=100000D;
		Propiedad propiedad = new Propiedad (precio);
		
		Double precioEsperado= precio;
		Double precioObtenido=propiedad.getPrecio();
		
		assertEquals(precioEsperado,precioObtenido);
		
	}
	
	@Test
	public void dadoQueTengoUnaPropiedadAlCargarlaALaInmobiliariaObtengoElTotalDePropiedades() {
		
		Inmobiliaria inmo = new Inmobiliaria();
		Double precio=100000D;
		Propiedad propiedad = new Propiedad (precio);
		inmo.cargar(propiedad);
		
		Integer resultadoEsperado=1;
		Integer resultadoObtenido = inmo.getTotalPropiedades();
		
		assertEquals(resultadoEsperado,resultadoObtenido);
	}
	
	@Test
	public void dadoQueNoTengoClienteAlCrearloObtengoSuDni() {
		
		Integer dni = 40674495;
		Cliente cliente = new Cliente (dni,"");
		
		Integer resultadoEsperado=dni;
		Integer resultadoObtenido=cliente.getDni();
		
		assertEquals(resultadoEsperado,resultadoObtenido);
	}
	@Test
	public void dadoQueTengoUnClienteAlCrearOtroIgualNoPuedoDuplicarlo() {
		Integer dni = 40674495;
		Cliente cliente = new Cliente (dni);		
		Cliente otroCliente = new Cliente (dni);
		Inmobiliaria inmo = new Inmobiliaria();
		Integer codigoCliente=cliente.hashCode();
//		assertTrue(cliente.equals(otroCliente));
		boolean carga=inmo.agregarCliente(cliente);
		boolean cargaDos=inmo.agregarCliente(otroCliente);
		//inmo.agregarCliente(otroCliente);
		assertFalse(inmo.agregarCliente(otroCliente));

//		assertTrue(cliente.equals(otroCliente));
	}
	
	@Test
	
	public void alExistirUnaListaDePropiedadesAlBuscarPorElIDObtendoLaPropiedad() {
		Long id= 1L;
		Double precio=100000D;
		
		Propiedad propiedad = new Propiedad (id, precio);
		Inmobiliaria inmo = new Inmobiliaria();
		inmo.cargar(propiedad);
		
		Propiedad resultadoEsperado=propiedad;
		Propiedad resultadoObtenido=inmo.buscar(1L);
		
		assertTrue(resultadoEsperado.equals(resultadoObtenido));
		
	}
	
	@Test
	public void alExistirUnaPropiedadDadaSuIdDeseoModificarlo() {
		Long id= 1L;
		Double precio=100000D;
		
		Propiedad propiedad = new Propiedad (id, precio);
		Inmobiliaria inmo = new Inmobiliaria();
		inmo.cargar(propiedad);
		
		Propiedad otraPropiedad = new Propiedad(id, 200000D);
		
		inmo.modificar(id,otraPropiedad);
		
		Propiedad resultadoEsperado=otraPropiedad;
		Propiedad resultadoObtenido=inmo.buscar(1L);
		
		assertTrue(resultadoEsperado.equals(resultadoObtenido));

		
	}
	@Test
	
	public void teniendoUnaPropiedadAlVenderlaCambiaSuTitular() {
		Long id= 1L;
		Double precio=100000D;
		Integer dni = 40674495;
		Cliente cliente = new Cliente (dni);
		Cliente otroCliente = new Cliente (39410007);
		
		Propiedad propiedad = new Propiedad (id, precio, cliente);
		
		propiedad.vender(otroCliente);
		
		Cliente resultadoEsperado=otroCliente;
		Cliente resultadoObtenido=propiedad.getDueño();
		
		assertTrue(resultadoEsperado.equals(resultadoObtenido));
		
	}
	
	@Test
	public void dadoQueTengoInmobiliariaAlIngresarUnMontoMinimoYMaximoObtengoLasPropiedadesQueTenganSuPrecioAcorde() {
		Inmobiliaria inmo = new Inmobiliaria();
		Double precio=100000D;
		Propiedad propiedad = new Propiedad (1L,precio);
		Propiedad propiedadDos = new Propiedad (2L,150000D);
		Propiedad propiedadTres = new Propiedad (3L,250000000D);
		inmo.cargar(propiedad);
		inmo.cargar(propiedadDos);
		inmo.cargar(propiedadTres);
		Double max =200000D;
		Double min=99999D;
		ArrayList <Propiedad> propiedadesFiltradas = new ArrayList<>();
		Integer nroPropiedadesEnPrecio=2;
		
		propiedadesFiltradas=inmo.buscarPrecio(max,min);
		
		Integer resultadoEsperado=nroPropiedadesEnPrecio;
		Integer resultadoObtenido=propiedadesFiltradas.size();
		
		assertTrue(resultadoEsperado.equals(resultadoObtenido));
	}
	
	@Test
	public void dadoQueExisteInmobiliariaAlFiltrarPorCiudadObtengoLasPropiedadesAdecuadas() {
		Inmobiliaria inmo = new Inmobiliaria();
		Double precio=100000D;
		Cliente cliente = new Cliente (40674495);
		Cliente otroCliente = new Cliente (39410007);
		Cliente otroClienteMas = new Cliente (11111111);
		String ciudad="San Justo";
		Propiedad propiedad = new Propiedad (1L,precio,cliente,ciudad);
		Propiedad propiedadDos = new Propiedad (2L,150000D,otroCliente,"San Justo");
		Propiedad propiedadTres = new Propiedad (3L,250000000D,otroClienteMas,"Ramos Mejia");
		inmo.cargar(propiedad);
		inmo.cargar(propiedadDos);
		inmo.cargar(propiedadTres);
		ArrayList <Propiedad> propiedadesFiltradas = new ArrayList<>();
		Integer nroPropiedadesEnCiudad=2;
		
		propiedadesFiltradas=inmo.buscarCiudad(ciudad);
		
		Integer resultadoEsperado=nroPropiedadesEnCiudad;
		Integer resultadoObtenido=propiedadesFiltradas.size();
		
		assertTrue(resultadoEsperado.equals(resultadoObtenido));
		
		
	}
}

	
