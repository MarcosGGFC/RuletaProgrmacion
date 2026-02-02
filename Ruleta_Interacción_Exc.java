package Tema_4_Programación_Orientada_a_Objetos;

import java.util.Scanner;

public class Ruleta_Interacción_Exc {

	public static void main(String[] args) {

		Ruleta_Logica_Exc ruleta = new Ruleta_Logica_Exc();
		Scanner sc = new Scanner(System.in);

		int saldo = 0;
		boolean saldoValido = false;

		do {
			try {
				System.out.print("Introduce tu saldo inicial: ");
				saldo = sc.nextInt();
                // Si ha habido un error al introducir "saldo" setSaldo lanza la excepción.
				ruleta.setSaldo(saldo);
				// Y los catch de despues los reciben y se reproduce el mensaje de dentro del metodo.
				saldoValido = true; // Si no hay errores, los throw no se ejecutan y no salta todo el try, haciendo que la condición se cambie y pueda salir del bucle..
			} catch (IllegalArgumentException error) { //Para indicar que el numero es incorrecto, ejemplo negativo.
				System.out.println(error.getMessage()); //Se ejecuta el mensaje del throw.
			} catch (Exception error) { // Por si el error es mas general, ej: has puesto una palabra.
				System.out.println("Error: Introduce un número entero válido.");
				sc.nextLine();
			}

		} while (!saldoValido);

		while (saldo > 0) {

			System.out.println("Tu saldo actual es: " + saldo);

			System.out.println("---------- MENÚ ----------");
			System.out.println("¿Qué opción quieres apostar?");
			System.out.println("1. Apostar a un color");
			System.out.println("2. Apostar a una fila");
			System.out.println("3. Apostar a par/impar");
			System.out.println("4. Apostar a un número");
			System.out.println("5. Apostar a una docena");
			int opcion = 0;
			boolean opcionValida = false;

			do {
				try {
					System.out.print("Elige tu opción: ");
					opcion = sc.nextInt();

					ruleta.setOpcion(opcion);

					opcionValida = true;

				} catch (IllegalArgumentException error) {
					System.out.println(error.getMessage());
				} catch (Exception error) {
					System.out.println("Error: Introduce un número entero válido.");
					sc.nextLine();
				}

			} while (!opcionValida);

			int eleccion = 0;
			boolean eleccionValida = false;

			switch (opcion) {
			case 1:
				System.out.println("¿A qué color?");
				System.out.println("1. Negro");
				System.out.println("2. Rojo");
				System.out.println("3. Verde");
				break;
			case 2:
				System.out.println("A qué fila quieres apostar?");
				System.out.println("1. Primera fila (la fila del número 1)");
				System.out.println("2. Segunda fila (la fila del número 2)");
				System.out.println("3. tercera fila (la fila del número 3)");
				break;
			case 3:
				System.out.println("¿Qué eliges?");
				System.out.println("1. Par");
				System.out.println("2. Impar");
				break;
			case 4:
				System.out.print("Elige un número: ");
				break;
			case 5:
				System.out.println("Elige docena:");
				System.out.println("1. 1ª docena (1–12)");
				System.out.println("2. 2ª docena (13–24)");
				System.out.println("3. 3ª docena (25–36)");
				break;
			}

			do {
				try {
					System.out.print("Elige tu eleccion: ");
					eleccion = sc.nextInt();

					ruleta.setEleccion(opcion, eleccion);

					eleccionValida = true;

				} catch (IllegalArgumentException error) {
					System.out.println(error.getMessage());
				} catch (Exception error) {
					System.out.println("Error: Introduce un número entero válido.");
					sc.nextLine();
				}
			} while (!eleccionValida);

			int apuesta = 0;
			boolean apuestaValida = false;

			do {
				try {
					System.out.print("¿Cuánto dinero quieres apostar?: ");
					apuesta = sc.nextInt();

					ruleta.setApuesta(apuesta, saldo);

					apuestaValida = true;
				} catch (IllegalArgumentException error) {
			        System.out.println(error.getMessage());
			    } catch (Exception error) {
					System.out.println("Error: Entrada no válida o número demasiado grande.");
					sc.nextLine();
				}
			} while (!apuestaValida);

			saldo -= apuesta;
			System.out.println("Apuesta aceptada. Saldo restante: " + saldo);

			System.out.println("Se tira la bolita....");
			ruleta.tirarbolita();

			int numero = ruleta.obtenerNumero();
			String color = ruleta.obtenerColor();

			System.out.println("Ha salido el " + numero + " " + color);

			boolean haGanado = ruleta.comprobarResultado(opcion, eleccion);

			if (haGanado) {
				System.out.println("¡ENHORABUENA! Has ganado.");
				saldo = ruleta.sumarApuesta(opcion, saldo, apuesta);
			} else {
				System.out.println("Lo sentimos, has perdido tu apuesta.");
			}

		}

		sc.close();
	}
}