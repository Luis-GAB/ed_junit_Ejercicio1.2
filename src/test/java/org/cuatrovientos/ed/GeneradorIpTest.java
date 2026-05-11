package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GeneradorIpTest {
	
	GeneradorIp generador;
	
	@BeforeEach
	void setUp() throws Exception {
		generador = new GeneradorIp();
	}
	
	@Test
	void testGenerarNumero() {
		for (int i = 0; i <= 999; i++) {
		    int actual = generador.generarNumero(0,254);
		    assertTrue(actual >= 0 && actual <= 254);
		}
	}
	
	@Test
	void testGenerarIp() {
		String actual = generador.generarIp();
		assertFalse(actual.startsWith("0"));
		assertFalse(actual.startsWith("0"));
	}

}
