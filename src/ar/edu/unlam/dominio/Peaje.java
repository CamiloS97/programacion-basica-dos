package ar.edu.unlam.dominio;


import java.util.ArrayList;
import java.util.HashSet;

public class Peaje {
	HashSet<Pase> pases = new HashSet<>(); 
	ArrayList<Tarifa> tarifas = new ArrayList<>(); 
	
	public Boolean agregar(Pase pase) {
		Boolean paseAgregado=pases.add(pase);
		return paseAgregado;
	}

	public HashSet<Vehiculo> obtenerVehiculosPasados() {
		HashSet<Vehiculo> vehiculos = new HashSet<>();
		for (Pase pase: pases) {
			vehiculos.add(pase.getVehiculo());
		}
		return vehiculos;
	}

	public Boolean agregarTarifa(Tarifa tarifa) {
		for(Tarifa tarifaExistente:tarifas) {
			if(tarifaExistente.getHasta()==null) {
				tarifaExistente.setHasta(tarifa.getDesde().minusSeconds(1));
			}
		}
		
		boolean agregada=this.tarifas.add(tarifa);
	
		return agregada;
	}

	public Double obtenerIngresosPorMes(String patente, Integer anio, Integer mes) {
		ArrayList<Tarifa> tarifasss = new ArrayList<>(); 
		Double total=0D;
		for(Pase pase:pases) {
			
			if(pase.getVehiculo().getPatente()==patente&&pase.getFechayHora().getYear()==anio&&pase.getFechayHora().getMonthValue()==mes) {
				for(Tarifa tarifa:tarifas) {
					if((pase.getFechayHora().isAfter(tarifa.getDesde())&&tarifa.getHasta()==null)||(pase.getFechayHora().isAfter(tarifa.getDesde())&&pase.getFechayHora().isBefore(tarifa.getHasta()))) {
						total +=tarifa.getValor();
						tarifasss.add(tarifa);
					}
				}
			}
			
		}
		
		return total;
	}


}
