package com.tema1;

import java.io.IOException;

public class LanzarCalculadora {

	public static void main(String[] args) throws IOException, InterruptedException {
		ProcessBuilder pb = new ProcessBuilder("calc.exe");

		// Iniciar el proyecto
		Process proceso = pb.start();

		System.out.println("Número de proceso: " + proceso.pid());
		System.out.println("Info del proceso: " + proceso.info());
	}
}