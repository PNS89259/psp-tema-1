package ejemplosProcess;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PingGoogle {
	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("Iniciando proceso padre.");

		// Lanzamos el comando ping a través de Runtime
		Process proceso = Runtime.getRuntime().exec("ping google.com");

		// Mostramos PID y estado inicial
		System.out.println("Proceso hijo lanzado con PID: " + proceso.pid());
		System.out.println("¿Está vivo el proceso hijo? " + proceso.isAlive());

		System.out.println("\nProceso Padre esperando a que el comando ping se complete.");
		// Ver líneas del proceso hijo
		BufferedReader reader = new BufferedReader(new InputStreamReader(proceso.getInputStream()));

		String linea;
		System.out.println("\nSalida de proceso hijo: ");
		while ((linea = reader.readLine()) != null) {
			System.out.println(linea);
		}

		// El proceso padre se congela aquí mientras el ping se ejecuta
		int codigoSalida = proceso.waitFor();

		// Se ejecuta cuando el comando ping finaliza automáticamente
		System.out.println("\nProceso hijo terminado.");
		System.out.println("¿Está vivo el proceso hijo? " + proceso.isAlive());
		System.out.println("Código de salida: " + codigoSalida);
	}
}