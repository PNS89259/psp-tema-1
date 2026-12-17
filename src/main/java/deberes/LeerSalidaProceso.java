package deberes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LeerSalidaProceso {

	public static void main(String[] args) {
		ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "dir");

		try {
			// 1. Iniciar el proceso
			Process proceso = pb.start();

			// 2. Obtener el InputStream del proceso y envolverlo en un BufferedReader
			// Usamos try-with-resources para garantizar el cierre del stream
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
				String linea;

				// 3. Leer línea a línea mientras haya contenido
				while ((linea = reader.readLine()) != null) {
					System.out.println(linea);
				}
			}

			// 4. Esperar a que el proceso termine y comprobar su código de salida
			int codigo = proceso.waitFor();
			System.out.println("\nProceso finalizado con código: " + codigo);

		} catch (IOException e) {
			System.err.println("Error de E/S al ejecutar el proceso: " + e.getMessage());
		} catch (InterruptedException e) {
			System.err.println("El hilo principal fue interrumpido: " + e.getMessage());
		}
	}
}