package com.krakedev.financiero.servicios.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class testDepositarJUnit {
	
	 @Test
	    public void testDepositarPositivo() {

	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1001");

	        cuenta.setSaldoActual(100);

	        boolean resultado = banco.depositar(50, cuenta);

	        assertTrue(resultado);
	        assertEquals(150, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testDepositarDecimales() {

	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1002");

	        cuenta.setSaldoActual(100);

	        boolean resultado = banco.depositar(25.50, cuenta);

	        assertTrue(resultado);
	        assertEquals(125.50, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testDepositarCero() {

	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1003");

	        cuenta.setSaldoActual(100);

	        boolean resultado = banco.depositar(0, cuenta);

	        assertFalse(resultado);
	        assertEquals(100, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testDepositarNegativo() {

	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1004");

	        cuenta.setSaldoActual(100);

	        boolean resultado = banco.depositar(-50, cuenta);

	        assertFalse(resultado);
	        assertEquals(100, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testAumentoCorrectoDelSaldo() {

	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1005");

	        cuenta.setSaldoActual(200);

	        banco.depositar(300, cuenta);

	        assertEquals(500, cuenta.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testSaldoNoCambiaDepositoInvalido() {

	        Banco banco = new Banco();
	        Cuenta cuenta = new Cuenta("1006");

	        cuenta.setSaldoActual(500);

	        banco.depositar(-100, cuenta);

	        assertEquals(500, cuenta.getSaldoActual(), 0.001);
	    }


}
