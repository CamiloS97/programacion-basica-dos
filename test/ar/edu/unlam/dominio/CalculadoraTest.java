package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class CalculadoraTest {
	private Calculadora calculadoraPrueba;
	Integer num1,num2;
	
	@Before
	public void inicializacion() {
	this.calculadoraPrueba=new Calculadora();
	this.num1=6;
	this.num2=3;
	calculadoraPrueba.setPrimerNumero(num1);
	calculadoraPrueba.setSegundoNumero(num2);
	
	}
	
	@Test
	public void dadoQueTengoDosNumerosCuandoLosSumoObetengosuresultado(){
		//preparacion
		
		Integer resultado=num1+num2;
		
		//ejecucion
		Integer suma = calculadoraPrueba.sumar();
		
		//verif
		
		assertEquals(resultado, suma);
		
	}
	
	@Test
	public void dadoQueTengoDosNumerosCuandoLosRestoObtengoSuResultado() {

		Integer resultado=num1-num2;
		
		Integer resta=calculadoraPrueba.restar();
		
		assertEquals(resultado,resta);
	}
	
	@Test
	public void dadoQueTengoDosNumerosCuandoLosMultiplicoObtengoSuResultado() {
		Integer resultado=num1*num2;
		
		Integer multiplicacion=calculadoraPrueba.multiplicar();
		
		assertEquals(resultado, multiplicacion);
		
	}
	
	@Test
	public void dadoQueTengoDosNumerosCuandoLosDividoObtengoSuResultado() {
		
		Integer resultado=num1/num2;
		
		Integer division=calculadoraPrueba.dividir();
		
		assertEquals(resultado, division);
		System.out.println(division);
		
	
	}
	@Test
	public void dadoQueTengoDosNumerosYElSegundoEsCeroCuandoLosDividoObetengoCero() {
		Integer cero=0;
		calculadoraPrueba.setSegundoNumero(0);
		Integer division=calculadoraPrueba.dividir();
		assertEquals(cero, division);
		System.out.println(division);
	}
		
	
	
}
