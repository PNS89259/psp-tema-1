package calculador;

public class Calculador {

	public static void main(String[] args) {
		if (args.length < 2) {
			System.err.println("Error: Debes meter dos números enteros.");
			System.exit(1);
		}

		try {
			int numermo1 = Integer.parseInt(args[0]);
			int numermo2 = Integer.parseInt(args[1]);

			int suma = numermo1 + numermo2;
			int resta = numermo1 - numermo2;
			int producto = numermo1 * numermo2;
			int division = numermo1 / numermo2;

			System.out.println("\nSuma: " + suma);
			System.out.println("Resta: " + resta);
			System.out.println("Producto: " + producto);
			System.out.println("division: " + division);

		} catch (NumberFormatException e) {
			System.err.println("Los números no son válidos.");
			System.exit(1);
		}
	}
}