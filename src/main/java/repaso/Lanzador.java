package repaso;

import java.io.IOException;
import java.util.Scanner;

public class Lanzador {

	public static void main(String[] args) throws IOException {
		// VARIABLES
		int opcion = 0;
		ProcessBuilder pb = new ProcessBuilder();
		String[] comando = null;
		Scanner teclado = new Scanner(System.in);
		String os = System.getProperty("os.name").toLowerCase();
		boolean esWindows = os.contains("win");

		System.out.println("=== LANZADOR DE APLICACIONES ===");
		System.out.println("1. Abrir calculadora");
		System.out.println("2. Abrir navegador");
		System.out.println("3. Abrir edit de texto");
		System.out.println("4. Salir");

		System.out.print("Selecciona una opción: ");
		opcion = teclado.nextInt();

		switch (opcion) {
		case 1: {
			comando = esWindows ? new String[] { "calc.exe" } : new String[] { "gnome-calculator" };

			break;
		}
		case 2: {
			comando = esWindows
					? new String[] { "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe" }
					: new String[] { "xdg-open" };

			break;
		}
		case 3: {
			comando = esWindows ? new String[] { "notepad.exe" } : new String[] { "gedit" };

			break;
		}
		case 4: {
			System.out.println("Has salido.");

			break;
		}
		default:
			throw new IllegalArgumentException("No es una opción elegible: " + opcion);
		}

		if (comando != null) {
			try {
				pb.command(comando);
				pb.start();
				System.out.println("Proceso lanzado.");

			} catch (IOException e) {
				System.out.println("Error al ejecutar: " + e.getMessage());
			}
		}

	}

}
