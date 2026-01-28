package Tema_4_Programación_Orientada_a_Objetos;

import java.util.Scanner;

public class Ruleta_Interacción {

	public static void main(String[] args) {

		Ruleta_Logica ruleta = new Ruleta_Logica();
		Scanner sc = new Scanner(System.in);

		int saldo;

		do {
			System.out.print("Introduce tu saldo inicial: ");
			saldo = sc.nextInt();
		} while (!ruleta.verificarSaldo(saldo));

		while (saldo > 0) {
			
			System.out.println("Tu saldo actual es: " + saldo);

			System.out.println("---------- MENÚ ----------");
			System.out.println("¿Qué opción quieres apostar?");
			System.out.println("1. Apostar a un color");
			System.out.println("2. Apostar a una fila");
			System.out.println("3. Apostar a par/impar");
			System.out.println("4. Apostar a un número");
			System.out.println("5. Apostar a una docena");
			System.out.print("Elige tu opción: ");
			int opcion = sc.nextInt();
			int eleccion = 0;
			int apuesta;

			switch (opcion) {
			case 1:
				System.out.println("¿A qué color?");
				System.out.println("1. Negro");
				System.out.println("2. Rojo");
				System.out.println("3. Verde");
				eleccion = sc.nextInt();
				break;
			case 2:
				System.out.println("A qué fila quieres apostar?");
				System.out.println("1. Primera fila (la fila del número 1)");
				System.out.println("2. Segunda fila (la fila del número 2)");
				System.out.println("3. tercera fila (la fila del número 3)");
				eleccion = sc.nextInt();
				break;
			case 3:
				System.out.println("¿Qué eliges?");
				System.out.println("1. Par");
				System.out.println("2. Impar");
				eleccion = sc.nextInt();
				break;
			case 4:
				System.out.print("Elige un numero");
				eleccion = sc.nextInt();
				break;
			case 5:
				System.out.println("Elige docena:");
				System.out.println("1. 1ª docena (1–12)");
				System.out.println("2. 2ª docena (13–24)");
				System.out.println("3. 3ª docena (25–36)");
				eleccion = sc.nextInt();
				break;
			}

			do {

				System.out.print("¿Cuánto dinero quieres apostar?: ");
				apuesta = sc.nextInt();

			} while (!ruleta.verificarApuesta(saldo,apuesta));

			saldo = ruleta.quitarApuesta(saldo, apuesta);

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