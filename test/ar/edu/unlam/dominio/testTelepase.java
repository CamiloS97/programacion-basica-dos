package ar.edu.unlam.dominio;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;

import org.junit.Test;

public class testTelepase {
	
	@Test
	public void dadoQueTengoUnGestorDePeajeAlCargarUnPaseObtengoUnResultadoExitoso(){
		Peaje telepase = new Peaje ();
		String patente="A01";
		String marca="Fiat";
		String modelo="Cronos";
		LocalDateTime fechayHora=LocalDateTime.of(2025,9,3,9,14,0);
		Vehiculo vehiculo = new Vehiculo(patente,marca,modelo);
		Pase pase = new Pase (vehiculo ,fechayHora);
		
		Boolean agregado = telepase.agregar(pase);
		assertTrue(agregado);
	}
	
	@Test
	public void dadoQueTengoUnGestorDePeajeAlCargar2PasesIgualesaObtengoFalso() {
		Peaje telepase = new Peaje ();
		String patente="A01";
		String marca="Fiat";
		String modelo="Cronos";
		LocalDateTime fechayHora=LocalDateTime.of(2025,9,3,9,14,0);
		//LocalDateTime otraFechayHora=LocalDateTime.of(2025,9,3,9,15,0);
		Vehiculo vehiculo = new Vehiculo(patente,marca,modelo);
		//Vehiculo otroVehiculo=new Vehiculo("B02","Chevrolet","Corsa");
		
		Pase pase = new Pase (vehiculo ,fechayHora);
		Vehiculo vehiculo2 = new Vehiculo(patente,"ch","corsa");
		Pase otroPase=new Pase(vehiculo2, fechayHora);
		Boolean agregado = telepase.agregar(pase);
		Boolean otroAgregado = telepase.agregar(otroPase);
		
		assertTrue(agregado);
		assertFalse(otroAgregado);
	}
	
	@Test
	public void dadoQueTengoUnaListaDePasesAlConsultarPorLosVehiculosObtengoLaCantidadSinRepetir() {
		Peaje telepase = new Peaje ();
		String patente="A01";
		String marca="Fiat";
		String modelo="Cronos";
		LocalDateTime fechayHora=LocalDateTime.of(2025,9,3,9,15,0);
		LocalDateTime fechayHora2=LocalDateTime.of(2025,9,3,9,16,0);
		LocalDateTime fechayHora3=LocalDateTime.of(2025,9,3,9,17,0);
		Vehiculo vehiculo = new Vehiculo(patente,marca,modelo);
		Vehiculo vehiculo2 = new Vehiculo("A02","ch","corsa");
		Pase pase = new Pase (vehiculo ,fechayHora);
		telepase.agregar(pase);
		Pase pase2 = new Pase (vehiculo2 ,fechayHora2);
		telepase.agregar(pase2);
		Pase pase3 = new Pase (vehiculo2 ,fechayHora3);
		telepase.agregar(pase3);
		HashSet<Vehiculo> vehiculosPasados=telepase.obtenerVehiculosPasados();
		Integer totalEsperado=2;
		Integer totalObtenido=vehiculosPasados.size();
		
		assertTrue(totalEsperado.equals(totalObtenido));
		
	}
	
	@Test
	public void dadoQueTengoUnGestorDePeajeAlAgregarUnaTarifaObtengoResultadoExitoso() {
		Peaje telepase = new Peaje ();
		LocalDateTime desde=LocalDateTime.of(2025,9,3,9,14,0);
		Double valor = 10000D;
		Tarifa tarifa = new Tarifa(desde,valor);
		
		Boolean agregada=telepase.agregarTarifa(tarifa);
		
		assertTrue(agregada);
		
		
	}
	
	@Test
	public void dadeQueTengoUnaListaDeTarifasAlAgregarUnaNuevaObtengoLaFechaDeCierreDeLaTarifaAnterior() {
		Peaje telepase = new Peaje ();
		LocalDateTime desde=LocalDateTime.of(2025,9,3,0,0,0);
		Double valor = 100D;
		Tarifa tarifa = new Tarifa(desde,valor);
		telepase.agregarTarifa(tarifa);	
		LocalDateTime desde2=LocalDateTime.of(2025,10,3,0,0,0);
		Tarifa tarifa2 = new Tarifa(desde2,110D);
		telepase.agregarTarifa(tarifa2);
		LocalDateTime desde3=LocalDateTime.of(2025,11,3,0,0,0);
		Tarifa tarifa3 = new Tarifa(desde3,120D);
		telepase.agregarTarifa(tarifa3);
		
		LocalDateTime fechaEsperada=desde3.minusSeconds(1);
		LocalDateTime fechaObtenida=telepase.tarifas.get(telepase.tarifas.size()-2).getHasta();
		
		assertTrue(fechaEsperada.equals(fechaObtenida));		
	}
	
	@Test
	public void dadoQueTengoUnGestorDePeajeAlBuscarPorMesObtengoLosIngresosDeUnAutoEnEseMes() {
		Peaje telepase = new Peaje ();
		String patente="A01";
		String marca="Fiat";
		String modelo="Cronos";
		Vehiculo vehiculo = new Vehiculo(patente,marca,modelo);
		LocalDateTime fechayHora=LocalDateTime.of(2025,9,5,9,15,0);
		LocalDateTime fechayHora2=LocalDateTime.of(2025,9,26,9,16,0);
		LocalDateTime fechayHora3=LocalDateTime.of(2025,9,17,9,17,0);
		LocalDateTime fechayHora4=LocalDateTime.of(2025,10,28,9,18,0);
		Pase pase = new Pase (vehiculo ,fechayHora);
		telepase.agregar(pase);
		Pase pase2 = new Pase (vehiculo ,fechayHora2);
		telepase.agregar(pase2);
		Pase pase3 = new Pase (vehiculo ,fechayHora3);
		telepase.agregar(pase3);
		Pase pase4 = new Pase (vehiculo ,fechayHora4);
		telepase.agregar(pase4);
		
		LocalDateTime desde=LocalDateTime.of(2025,9,1,0,0,0);
		Double valor = 100D;
		Tarifa tarifa = new Tarifa(desde,valor);
		telepase.agregarTarifa(tarifa);	
		LocalDateTime desde2=LocalDateTime.of(2025,9,15,0,0,0);
		Tarifa tarifa2 = new Tarifa(desde2,110D);
		telepase.agregarTarifa(tarifa2);
		LocalDateTime desde3=LocalDateTime.of(2025,9,25,0,0,0);
		Tarifa tarifa3 = new Tarifa(desde3,120D);
		telepase.agregarTarifa(tarifa3);
		LocalDateTime desde4=LocalDateTime.of(2025,9,27,0,0,0);
		Tarifa tarifa4 = new Tarifa(desde4,10000D);
		telepase.agregarTarifa(tarifa4);
		
		Integer anio=2025;
		Integer mes=9;
		Double pasesPorMes=telepase.obtenerIngresosPorMes(patente,anio,mes);
		
		assertTrue(pasesPorMes.equals(330D));
	}
	
}
