package ejemplosProcessBuilder;

import java.io.File;
import java.io.IOException;

public class RedirigirSalida {

	public static void main(String[] args) throws IOException, InterruptedException {
		ProcessBuilder pb = new ProcessBuilder("ping", "google.com");

		// Redirigir a fichero
		pb.redirectOutput(new File(
				"C:\\Users\\Hugo\\Documents\\workspaces\\psp\\eclipse\\tema1\\tema1\\src\\main\\java\\ejemplosProcessBuilder\\RedirigirSalida-salida.txt"));
		pb.redirectError(new File(
				"C:\\Users\\Hugo\\Documents\\workspaces\\psp\\eclipse\\tema1\\tema1\\src\\main\\java\\ejemplosProcessBuilder\\RedirigirSalida-errores.txt"));

		Process p = pb.start();

		// Esperamos y mostramos el código de salida
		int codigo = p.waitFor();
		System.out.println("\nEl proceso terminó con código: " + codigo);
	}
}