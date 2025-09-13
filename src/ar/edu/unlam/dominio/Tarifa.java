package ar.edu.unlam.dominio;

import java.time.LocalDateTime;

public class Tarifa {
	
	private Integer id;
	private LocalDateTime desde;
	private LocalDateTime hasta;
	private Double valor;
	
	public Tarifa(LocalDateTime desde, Double valor) {
		this.valor = valor;
		this.desde=desde;
	}

	public LocalDateTime getHasta() {
		return hasta;
	}

	public void setHasta(LocalDateTime hasta) {
		this.hasta = hasta;
	}

	public LocalDateTime getDesde() {
		return desde;
	}

	public void setDesde(LocalDateTime desde) {
		this.desde = desde;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}
	
	
	
}
