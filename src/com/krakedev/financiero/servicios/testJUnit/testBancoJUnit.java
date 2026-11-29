package com.krakedev.financiero.servicios.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class testBancoJUnit {
	
	
	 @Test
	    public void testCrearCuenta() {

	        // Crear objetos
	        Banco banco = new Banco();
	        Cliente cliente = new Cliente();

	        // Ejecutar el metodo
	        Cuenta cuenta = banco.crearCuenta(cliente);

	        // Validar que la cuenta no sea null
	        assertNotNull(cuenta);

	        // Validar que el primer codigo sea 1000
	        assertEquals("1000", cuenta.getId());

	        // Validar que el tipo de cuenta sea A (Ahorros)
	        assertEquals("A", cuenta.getTipo());

	        // Validar que el propietario sea el cliente recibido
	        assertSame(cliente, cuenta.getPropietario());

	        // Validar que ultimoCodigo se haya incrementado
	        assertEquals(1001, banco.getUltimoCodigo());
	    }

	    @Test
	    public void testCrearVariasCuentas() {

	        // Crear objetos
	        Banco banco = new Banco();
	        Cliente cliente1 = new Cliente();
	        Cliente cliente2 = new Cliente();
	        Cliente cliente3 = new Cliente();

	        // Crear tres cuentas
	        Cuenta cuenta1 = banco.crearCuenta(cliente1);
	        Cuenta cuenta2 = banco.crearCuenta(cliente2);
	        Cuenta cuenta3 = banco.crearCuenta(cliente3);

	        // Validar los codigos consecutivos
	        assertEquals("1000", cuenta1.getId());
	        assertEquals("1001", cuenta2.getId());
	        assertEquals("1002", cuenta3.getId());

	        // Validar que los codigos sean unicos
	        assertNotNull(cuenta1.getId());
	        assertNotNull(cuenta2.getId());
	        assertNotNull(cuenta3.getId());

	        // Validar el ultimo codigo
	        assertEquals(1003, banco.getUltimoCodigo());

	        // Validar los propietarios
	        assertSame(cliente1, cuenta1.getPropietario());
	        assertSame(cliente2, cuenta2.getPropietario());
	        assertSame(cliente3, cuenta3.getPropietario());
	    }
	

}
