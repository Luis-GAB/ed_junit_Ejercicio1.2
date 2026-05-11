package org.cuatrovientos.ed;

import java.util.Random;

public class GeneradorIp {
	
	public int generarNumero(int min, int max) {
		Random numRandom = new Random();
		return numRandom.nextInt(min,max);
	}
	
	public String generarIp() {
		String ip = "";
		for (int i = 0; i <= 4; i++) {
			ip = ip + generarNumero(0, 254) + ".";
		}
		return ip;
	}

}
