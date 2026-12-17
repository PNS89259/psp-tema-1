package com.tema1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class LanzarCompiladoC {

	public static void main(String[] args) throws IOException, InterruptedException {
		// Llamar al programa de C
		Process procesohijo = new ProcessBuilder(
				"C:\\Users\\Hugo\\Documents\\workspaces\\psp\\ejemplo-inputStream\\bin\\Debug\\ejemplo-inputStream")
				.start();

		InputStream myIS = procesohijo.getInputStream();

		InputStreamReader myISR = new InputStreamReader(myIS);

		BufferedReader myBR = new BufferedReader(myISR);

		String line;
		System.out.println("Salida de proceso hijo: ");

		while ((line = myBR.readLine()) != null) {
			System.out.println(line);
		}
	}
}
