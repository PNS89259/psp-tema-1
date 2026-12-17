package deberes;

import java.io.File;
import java.io.IOException;

public class EjecutarGrep {

	public static void main(String[] args) {
		// 1. Validar que se hayan recibido los 3 argumentos obligatorios por línea de
		// comandos
		if (args.length < 3) {
			System.err.println("Uso incorrecto del programa.");
			System.err.println(
					"Sintaxis requerida: java EjecutarGrep <texto_buscado> <fichero_origen> <fichero_destino>");
			System.err.println("Ejemplo: java EjecutarGrep \"public\" MiClase.java resultado.txt");
			System.exit(1);
		}

		// Extracción de argumentos
		String textoBuscado = args[0];
		String rutaOrigen = args[1];
		String rutaDestino = args[2];

		File ficheroOrigen = new File(rutaOrigen);
		File ficheroDestino = new File(rutaDestino);

		// Comprobar existencia del fichero de origen
		if (!ficheroOrigen.exists()) {
			System.err.println("Error: El fichero de origen '" + rutaOrigen + "' no existe.");
			System.exit(1);
		}

		try {
			// 2. Crear ProcessBuilder invocando 'grep' pasando solo la cadena de texto a
			// buscar
			ProcessBuilder pb = new ProcessBuilder("findstr", textoBuscado);

			// 3. REDIRECCIÓN DE ENTRADA: El proceso lee la entrada estándar desde el
			// fichero de origen
			pb.redirectInput(ficheroOrigen);

			// 4. REDIRECCIÓN DE SALIDA: La salida estándar se guarda en el fichero de
			// destino
			pb.redirectOutput(ficheroDestino);

			// Redirigir errores a la consola para visibilidad
			pb.redirectError(ProcessBuilder.Redirect.INHERIT);

			System.out.println("Procesando filtro con findstr...");
			System.out.println("-> Texto buscado: \"" + textoBuscado + "\"");
			System.out.println("-> Fichero origen: " + ficheroOrigen.getAbsolutePath());
			System.out.println("-> Fichero destino: " + ficheroDestino.getAbsolutePath());

			// 5. Iniciar proceso y esperar finalización
			Process p = pb.start();
			int codigoSalida = p.waitFor();

			// Interpretar códigos de salida
			if (codigoSalida == 0) {
				System.out.println("\nTexto encontrado, mira en " + rutaDestino);
			} else if (codigoSalida == 1) {
				System.out.println("\nNo se encontró el texto." + textoBuscado);
			} else {
				System.err.println("\nError inesperado: " + codigoSalida);
			}

		} catch (IOException e) {
			System.err.println("Error de E/S al lanzar el proceso: " + e.getMessage());
		} catch (InterruptedException e) {
			System.err.println("El proceso fue interrumpido: " + e.getMessage());
			Thread.currentThread().interrupt();
		}
	}
}