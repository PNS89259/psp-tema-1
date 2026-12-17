package calculador;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) throws IOException, InterruptedException {
		Scanner teclado = new Scanner(System.in);

		System.out.print("Dime número 1: ");
		String numero1 = teclado.nextLine();

		System.out.print("Dime número 2: ");
		String numero2 = teclado.nextLine();

		/*
		 * Metemos el Classpath del proyecto para que la JVM encuentre Calculador.class
		 * en la carpeta 'bin' de Eclipse. También hay que meter el nombre del package.
		 */
		String classpath = System.getProperty("java.class.path");
		// String javaHome = System.getProperty("java.home");
		// String javaBin = javaHome + File.separator + "bin" + File.separator + "java";
		// String nombreClase = Calculador.class.getName();

		ProcessBuilder pb = new ProcessBuilder("java", "-cp", classpath, "calculador.Calculador", numero1, numero2);
		// ProcessBuilder pb = new ProcessBuilder(javaBin, "-cp", classpath,
		// "nombreClase", numero1, numero2)

		// Redireccionar errores del hijo
		pb.redirectErrorStream(true);

		try {
			pb.inheritIO();
			Process p = pb.start();

			BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));

			String linea;
			while ((linea = reader.readLine()) != null) {
				System.out.println(linea);
			}

			int codigo = p.waitFor();
			System.out.println("\nProceso hijo finalizó con código: " + codigo);

			reader.close();

		} catch (IOException e) {
			System.err.println("Error de E/S al comunicar con el proceso hijo: " + e.getMessage());

		} catch (InterruptedException e) {
			System.err.println("Proceso fue interrumpido: " + e.getMessage());
			Thread.currentThread().interrupt();

		}
	}
}