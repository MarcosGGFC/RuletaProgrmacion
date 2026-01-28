package Tema_4_Programación_Orientada_a_Objetos;

public class Ruleta_Logica {

	// Atributos
	final String[] COLORES = { "verde", "rojo", "negro", "rojo", "negro", "rojo", "negro", "rojo", "negro",
			"rojo", "negro", "negro", "rojo", "negro", "rojo", "negro", "rojo", "negro", "rojo", "rojo", "negro",
			"rojo", "negro", "rojo", "negro", "rojo", "negro", "rojo", "negro", "negro", "rojo", "negro", "rojo",
			"negro", "rojo", "negro", "rojo" };
	
	final int MULTIPLICADOR_NUMERO = 36;
	final int MULTIPLICADOR_COLOR = 2;
	final int MULTIPLICADOR_FILA = 2;
	final int MULTIPLICADOR_PAR_IMPAR = 2;
	final int MULTIPLICADOR_DOCENA = 3;
	
	int bolita;
	int saldo;

	boolean verificarSaldo(int saldo) {
		if (saldo > 0)
			return true;

		return false;

	}

	boolean verificarApuesta(int saldo, int apuesta) {

		if (apuesta > 0 && apuesta < saldo)
			return true;

		return false;

	}

	int quitarApuesta(int saldo, int apuesta) {

		return saldo = saldo - apuesta;

	}

	void tirarbolita() { // Mod estado de bolita
		this.bolita = (int) (Math.random() * COLORES.length);
	}
	
	int obtenerNumero() {
		return this.bolita;
	}

	String obtenerColor() {
		return COLORES[this.bolita];
	}
	
	boolean comprobarResultado(int opcion, int eleccion) {

		switch (opcion) {
		case 1: // COLOR
			if ((eleccion == 1) && (COLORES[this.bolita].equals("negro")))
				return true;
			if ((eleccion == 2) && (COLORES[this.bolita].equals("rojo")))
				return true;
			if ((eleccion == 3) && (COLORES[this.bolita].equals("verde")))
				return true;

		case 2: // FILA
			if (this.bolita == 0)
				return false;
			if ((eleccion == 1) && (this.bolita % 3 == 1))
				return true;
			if ((eleccion == 2) && (this.bolita % 3 == 2))
				return true;
			if ((eleccion == 3) && (this.bolita % 3 == 0))
				return true;

		case 3: // PAR/IMPAR
			if (this.bolita == 0)
				return false;
			if ((eleccion == 1) && (this.bolita % 2 == 0))
				return true; // Par
			if ((eleccion == 2) && (this.bolita % 2 != 0))
				return true; // Impar

		case 4: // NÚMERO EXACTO
			if (eleccion == this.bolita)
				return true;

		case 5: // DOCENA
			if (eleccion == 1 && (this.bolita >= 1 && this.bolita <= 12))
				return true;
			if (eleccion == 2 && (this.bolita >= 13 && this.bolita <= 24))
				return true;
			if (eleccion == 3 && (this.bolita >= 25 && this.bolita <= 36))
				return true;

		default:
			return false;
		}

	}

	int sumarApuesta(int opcion, int saldo, int apuesta) {
		switch (opcion) {
		case 1 :
			return saldo = saldo + (apuesta * MULTIPLICADOR_COLOR);
		case 2:
			return saldo = saldo + (apuesta * MULTIPLICADOR_FILA);
		case 3:
			return saldo = saldo + (apuesta * MULTIPLICADOR_PAR_IMPAR);
		case 4:
			return saldo = saldo + (apuesta * MULTIPLICADOR_NUMERO);
		case 5:
			return saldo = saldo + (apuesta * MULTIPLICADOR_DOCENA);
		default : return saldo;
		}
	}
}