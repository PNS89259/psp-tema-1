package deberes;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class EjecutarComandoTimeoutWindows {
	// Constante que define el tiempo máximo de espera (3000 ms = 3 segundos)
	private static final long MAX_TIEMPO_MS = 3000;

	public static void main(String[] args) {
		// Comando por defecto para Windows
		String[] comando = { "cmd.exe", "/c", "dir", "C:\\Users\\Hugo\\Documents\\drive\\3. Trabajo\\dam-2" };

		try {
			// 1. Instanciar ProcessBuilder con el comando
			ProcessBuilder pb = new ProcessBuilder(comando);

			// Redirigimos E/S para ver la salida del 'dir' directamente en la consola de
			// Eclipse
			pb.inheritIO();

			System.out.println("Lanzando proceso: " + String.join(" ", comando));
			System.out.println("Tiempo máximo de espera: " + MAX_TIEMPO_MS + " ms\n");

			// 2. Iniciar el proceso hijo
			Process proceso = pb.start();

			// 3. Esperar un tiempo máximo con waitFor(timeout, unit)
			// Devuelve true si el proceso finaliza a tiempo, false si salta el timeout
			boolean finalizoATiempo = proceso.waitFor(MAX_TIEMPO_MS, TimeUnit.MILLISECONDS);

			if (finalizoATiempo) {
				int codigo = proceso.exitValue();
				System.out.println("\nEl proceso finalizó dentro del tiempo.");
				System.out.println("Código de salida: " + codigo);
			} else {
				System.err.println("\nEl proceso NO finalizó dentro del tiempo.");

				// Intento 1: Destrucción ordenada (solicitud suave)
				proceso.destroy();

				// Damos un margen de 1 segundo para ver si responde a destroy()
				if (!proceso.waitFor(1000, TimeUnit.MILLISECONDS)) {
					System.err.println("El proceso no respondió al cierre ordenado. Llamamos al cierre forzado.");
					// Intento 2: Cierre forzado inmediato
					proceso.destroyForcibly();
				}

				System.out.println("El proceso hijo ha sido finalizado por timeout.");
			}

		} catch (IOException e) {
			System.err.println("Error de E/S al lanzar el proceso: " + e.getMessage());

		} catch (InterruptedException e) {
			// Se captura si el hilo principal es interrumpido durante el waitFor
			System.err.println("La espera fue interrumpida: " + e.getMessage());
			Thread.currentThread().interrupt();
		}
	}
}