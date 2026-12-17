package ejemplosProcess;

import java.io.IOException;

public class LanzarBloc {
	public static void main(String[] args) throws IOException, InterruptedException {
		// Instanciar e iniciar proceso
		Process proceso = Runtime.getRuntime().exec("notepad.exe hola.txt");

		// Info del proceso
		System.out.println("Número de proceso (PID): " + proceso.pid());
		System.out.println("Info del proceso: " + proceso.info());

		System.out.println("Proceso padre en espera. Cierra el Bloc de notas para continuar...");

		// waitFor() bloquea el hilo principal de Java hasta que el proceso
		// (notepad.exe) finaliza
		// Solo se imprime cuando cierras la ventana del Bloc de notas
		System.out.println("Proceso hijo finalizado. Código de salida: " + proceso.waitFor());
	}
}