package ar.edu.unlam.dominio;

public class Calculadora {
	Integer primerNumero, segundoNumero;
	public Calculadora(){}
	
	public Calculadora(Integer primerNumero, Integer segundoNumero) {
		this.primerNumero=primerNumero;
		this.segundoNumero=segundoNumero;
		
	}
	
	public void setPrimerNumero(Integer numero) {
		this.primerNumero=numero;
	}
	public void setSegundoNumero(Integer numero) {
		this.segundoNumero=numero;
	}
	public Integer sumar() {
		Integer suma = this.primerNumero+this.segundoNumero;
		return suma;
	}
	public Integer restar() {
		Integer resta = this.primerNumero-this.segundoNumero;
		return resta;
	}

	public Integer multiplicar() {
		Integer multi= this.primerNumero*this.segundoNumero;
		return multi;
	}

	public Integer dividir() {		
		Integer division;
		if(this.segundoNumero==0) {
			division=0;
		}else {
			division=this.primerNumero/this.segundoNumero;
		}
		return division;
	}
		
}
