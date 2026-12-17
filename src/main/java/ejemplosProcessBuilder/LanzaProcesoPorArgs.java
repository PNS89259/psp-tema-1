package ejemplosProcessBuilder;

import java.io.IOException;

public class LanzaProcesoPorArgs {
	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("Debes dar un comando como argumento de línea de comandos en Run Configugurations.");
			System.out.println("Ejemplo: ping google.com");
			System.exit(1);
		}

		try {
			// Parámetros se pasan al creador de ProcessBuilder
			ProcessBuilder pb = new ProcessBuilder(args);

			// Proceso hijo hereda la entrada y salida estándar del padre
			pb.inheritIO();
			Process p = pb.start();

			// Esperamos y obtenemos el código de salida
			int codigo = p.waitFor();
			System.out.println("\nEl proceso terminó con código: " + codigo);

		} catch (IOException e) {
			System.err.println("Error de E/S al lanzar el proceso: " + e.getMessage());

		} catch (InterruptedException e) {
			System.err.println("El proceso fue interrumpido mientras esperaba su finalización: " + e.getMessage());
		}
	}
}
