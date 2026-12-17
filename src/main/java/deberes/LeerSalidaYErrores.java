package deberes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LeerSalidaYErrores {
	public static void main(String[] args) {
		// Si se pasa una ruta por parámetro la usa; si no, usará un nombre que
		// provóquele error
		// para que podamos ver cómo captura el flujo de stderr.
		String rutaAExplorar = (args.length > 0) ? args[0] : "directorio-para-error";

		// Configurar el comando según el sistema operativo
		ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "dir", rutaAExplorar);

		try {
			// 1. Iniciar el proceso
			Process proceso = pb.start();

			// 2. CAPTURAR Y LEER LA SALIDA ESTÁNDAR (stdout)
			try (BufferedReader stdReader = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
				String linea;
				while ((linea = stdReader.readLine()) != null) {
					System.out.println(linea);
				}
			}

			// 3. CAPTURAR Y LEER EL CANAL DE ERROR (stderr)
			try (BufferedReader errReader = new BufferedReader(new InputStreamReader(proceso.getErrorStream()))) {
				String lineaError;
				while ((lineaError = errReader.readLine()) != null) {
					System.err.println(lineaError);
				}
			}

			// 4. ESPERAR A QUE EL PROCESO TERMINE Y OBTENER EL CÓDIGO DE SALIDA
			int codigo = proceso.waitFor();
			System.out.println("\nEl proceso finalizó con código: " + codigo);

		} catch (IOException e) {
			System.err.println("Error de E/S al intentar ejecutar el proceso: " + e.getMessage());
		} catch (InterruptedException e) {
			System.err.println("El proceso hijo fue interrumpido: " + e.getMessage());
			Thread.currentThread().interrupt();
		}
	}
}