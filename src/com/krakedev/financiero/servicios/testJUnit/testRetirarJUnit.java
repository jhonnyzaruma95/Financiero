package com.krakedev.financiero.servicios.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class testRetirarJUnit {
	
	 @Test
	    public void testRetirarPositivo() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1001");

	        cuenta.setSaldoActual(500);

	        boolean resultado = banco.retirar(100, cuenta);

	        assertTrue(resultado);
	        assertEquals(400, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testRetirarConDecimales() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1002");

	        cuenta.setSaldoActual(500);

	        boolean resultado = banco.retirar(150.50, cuenta);

	        assertTrue(resultado);
	        assertEquals(349.50, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testRetirarCero() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1003");

	        cuenta.setSaldoActual(500);

	        boolean resultado = banco.retirar(0, cuenta);

	        assertFalse(resultado);
	        assertEquals(500, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testRetirarNegativo() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1004");

	        cuenta.setSaldoActual(500);

	        boolean resultado = banco.retirar(-100, cuenta);

	        assertFalse(resultado);
	        assertEquals(500, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testRetirarMayorAlSaldo() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1005");

	        cuenta.setSaldoActual(500);

	        boolean resultado = banco.retirar(600, cuenta);

	        assertFalse(resultado);
	        assertEquals(500, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testRetirarSaldoCompleto() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1006");

	        cuenta.setSaldoActual(500);

	        boolean resultado = banco.retirar(500, cuenta);

	        assertTrue(resultado);
	        assertEquals(0, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testSaldoDisminuyeCorrectamente() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1007");

	        cuenta.setSaldoActual(1000);

	        banco.retirar(300, cuenta);

	        assertEquals(700, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testSaldoNoCambiaCuandoRetiroEsInvalido() {
	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1008");

	        cuenta.setSaldoActual(1000);

	        banco.retirar(1500, cuenta);

	        assertEquals(1000, cuenta.getSaldoActual(), 0.001);
	    }

	

}
