package ejemplosProcessBuilder;

import java.io.IOException;

public class LanzarBloc {

	public static void main(String[] args) throws IOException, InterruptedException {

		ProcessBuilder pb = new ProcessBuilder("notepad.exe", "hola.txt");

		// Iniciar el proceso hijo
		Process proceso = pb.start();

		System.out.println("Número de proceso (PID): " + proceso.pid());
		System.out.println("Info del proceso: " + proceso.info());

		System.out.println("Proceso padre en espera. Cierra el Bloc de notas para continuar.");

		// exitValue() consulta inmediatamente el código de finalización
		if (!proceso.isAlive()) {
			System.out.println("Proceso terminado, código: " + proceso.exitValue());
		} else {
			System.out.println("Proceso en ejecución en segundo plano.");
		}

		// waitFor() detiene el programa Java hasta que el proceso externo (notepad.exe)
		// termina
		System.out.println("Proceso hijo finalizado, código: " + proceso.waitFor());
	}
}