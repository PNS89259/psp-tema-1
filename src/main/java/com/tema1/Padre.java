package com.tema1;

import java.io.IOException;
import java.io.PrintWriter;

public class Padre {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		ProcessBuilder pb = new ProcessBuilder("java", "Hijo");
		Process p = pb.start();

		PrintWriter salida = new PrintWriter(p.getOutputStream());

		salida.println("Hola desde el padre ");
		salida.flush();

		p.waitFor();

	}
}
