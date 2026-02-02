package Tema_4_Programación_Orientada_a_Objetos;

public class Ruleta_Logica_Exc {

	// Atributos
	private final String[] COLORES = { "verde", "rojo", "negro", "rojo", "negro", "rojo", "negro", "rojo", "negro",
			"rojo", "negro", "negro", "rojo", "negro", "rojo", "negro", "rojo", "negro", "rojo", "rojo", "negro",
			"rojo", "negro", "rojo", "negro", "rojo", "negro", "rojo", "negro", "negro", "rojo", "negro", "rojo",
			"negro", "rojo", "negro", "rojo" };
	
	private final int MULTIPLICADOR_NUMERO = 36;
	private final int MULTIPLICADOR_COLOR = 2;
	private int MULTIPLICADOR_FILA = 2;
	private final int MULTIPLICADOR_PAR_IMPAR = 2;
	private final int MULTIPLICADOR_DOCENA = 3;
	
	private int bolita;
	public int saldo;

	public void setSaldo(int saldo) {
		if (saldo <= 0) {
            throw new IllegalArgumentException("Error: El saldo inicial debe ser mayor a 0.");
        }
	}
	
	public void setApuesta(int apuesta, int saldo) {
	    if (apuesta <= 0) {
	    	throw new IllegalArgumentException("Error: La apuesta debe ser mayor a 0");
	    }
	    if (apuesta > saldo) {
	        throw new IllegalArgumentException("Error: Saldo insuficiente para la apuesta"); 
	    }
	}
	
	public void setOpcion(int opcion) {
	    if (opcion < 1 || opcion > 5) {
	        throw new IllegalArgumentException("Error: Opción de menú no válida (debe ser entre 1 y 5)");
	    }
	}
	
	public void setEleccion(int opcion, int eleccion) {
	    if (opcion == 1 && (eleccion < 1 || eleccion > 3)) {
	        throw new IllegalArgumentException("Error: Opción no válida (Color)");
	    }
	    if (opcion == 2 && (eleccion < 1 || eleccion > 3)) {
	        throw new IllegalArgumentException("Error: Opción no válida (Fila)");
	    }
	    if (opcion == 3 && (eleccion < 1 || eleccion > 2)) {
	        throw new IllegalArgumentException("Error: Opción no válida (Paridad)");
	    }
	    if (opcion == 4 && (eleccion < 1 || eleccion > 36)) {
	        throw new IllegalArgumentException("Error: Opción no válida (Número)");
	    }
	    if (opcion == 5 && (eleccion < 1 || eleccion > 3)) {
	        throw new IllegalArgumentException("Error: Opción no válida (Docena)");
	    }
	}

	public void tirarbolita() { 
		
		this.bolita = (int) (Math.random() * COLORES.length);
	}
	
	public int obtenerNumero() {
		return this.bolita;
	}

	public String obtenerColor() {
		return COLORES[this.bolita];
	}
	
	public boolean comprobarResultado(int opcion, int eleccion) {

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

	public int sumarApuesta(int opcion, int saldo, int apuesta) {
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