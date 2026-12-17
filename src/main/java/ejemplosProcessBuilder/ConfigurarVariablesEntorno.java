package ejemplosProcessBuilder;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;

public class ConfigurarVariablesEntorno {
	public static void main(String[] args) throws IOException, InterruptedException {
		ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "echo La variable vale: %WORKSAPCES%");

		// Configurar la variable de entorno ANTES de iniciar el proceso
		Map<String, String> env = pb.environment();
		env.put("WORKSAPCES", "C:\\Users\\Hugo\\Documents\\workspaces");

		// Cambiar el directorio de trabajo
		pb.directory(new File("C:\\Windows"));

		// Iniciar el proceso cuando ya está todo configurado
		Process p = pb.start();

		// Leer la salida estándar del proceso
		BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));

		// Mostrar
		String line;
		System.out.println("Salida de proceso hijo: ");

		while ((line = reader.readLine()) != null) {
			System.out.println(line);
		}
	}
}