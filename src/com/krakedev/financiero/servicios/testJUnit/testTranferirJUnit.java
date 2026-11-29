package com.krakedev.financiero.servicios.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class testTranferirJUnit {
	
	  @Test
	    public void testTransferenciaPositiva() {

	        Banco banco = new Banco();

	        Cuenta origen = new Cuenta("001");
	        Cuenta destino = new Cuenta("002");

	        origen.setSaldoActual(1000);
	        destino.setSaldoActual(500);

	        boolean resultado = banco.transferir(200, origen, destino);

	        assertTrue(resultado);
	        assertEquals(800, origen.getSaldoActual(), 0.001);
	        assertEquals(700, destino.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testTransferenciaConDecimales() {

	        Banco banco = new Banco();

	        Cuenta origen = new Cuenta("003");
	        Cuenta destino = new Cuenta("004");

	        origen.setSaldoActual(500.75);
	        destino.setSaldoActual(100.50);

	        boolean resultado = banco.transferir(50.25, origen, destino);

	        assertTrue(resultado);
	        assertEquals(450.50, origen.getSaldoActual(), 0.001);
	        assertEquals(150.75, destino.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testTransferenciaMontoCero() {

	        Banco banco = new Banco();

	        Cuenta origen = new Cuenta("005");
	        Cuenta destino = new Cuenta("006");

	        origen.setSaldoActual(500);
	        destino.setSaldoActual(300);

	        boolean resultado = banco.transferir(0, origen, destino);

	        assertFalse(resultado);
	        assertEquals(500, origen.getSaldoActual(), 0.001);
	        assertEquals(300, destino.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testTransferenciaMontoNegativo() {

	        Banco banco = new Banco();

	        Cuenta origen = new Cuenta("007");
	        Cuenta destino = new Cuenta("008");

	        origen.setSaldoActual(500);
	        destino.setSaldoActual(300);

	        boolean resultado = banco.transferir(-100, origen, destino);

	        assertFalse(resultado);
	        assertEquals(500, origen.getSaldoActual(), 0.001);
	        assertEquals(300, destino.getSaldoActual(), 0.001);
	    }

	    @Test
	    public void testTransferenciaMayorAlSaldo() {

	        Banco banco = new Banco();

	        Cuenta origen = new Cuenta("009");
	        Cuenta destino = new Cuenta("010");

	        origen.setSaldoActual(100);
	        destino.setSaldoActual(300);

	        boolean resultado = banco.transferir(200, origen, destino);

	        assertFalse(resultado);
	        assertEquals(100, origen.getSaldoActual(), 0.001);
	        assertEquals(300, destino.getSaldoActual(), 0.001);
	    }


}
