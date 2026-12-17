package repaso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class InfoSistema {

	public static void main(String[] args) {
		String osName = System.getProperty("os.name").toLowerCase();
		boolean esWindows = osName.contains("win");
		boolean esMac = osName.contains("mac");

		String[] usuario = new String[] { "whoami" };
		String[] hostname = new String[] { "hostname" };

		String[] red;
		if (esWindows) {
			red = new String[] { "ipconfig" };
		} else if (esMac) {
			red = new String[] { "ifconfig" };
		} else {
			red = new String[] { "ip", "addr" };
		}

		List<String[]> comandos = List.of(usuario, hostname, red);

		for (String[] cmd : comandos) {
			try {
				ProcessBuilder pb = new ProcessBuilder(cmd);

				Process p = pb.start();

				try (BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
					String linea;
					while ((linea = reader.readLine()) != null) {
						System.out.println(linea);
					}
				}

				p.waitFor();

			} catch (IOException e) {
				System.err.println("Error de E/S al lanzar el comando: " + e.getMessage());

			} catch (InterruptedException e) {
				System.err.println("Proceso interrumpido: " + e.getMessage());
				Thread.currentThread().interrupt();
			}
		}
	}
}
