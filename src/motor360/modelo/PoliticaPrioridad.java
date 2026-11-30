package motor360.modelo;

public final class PoliticaPrioridad {
	public static final int MINIMO = 1;

	public static final int MAXIMO = 5;

	public static final int UMBRAL_CRITICO = 25;

	public static final int PESO_RIESGO = 3;

	public static final int PESO_AFECTACION = 2;

	public static final int PESO_SEVERIDAD = 2;

	public static final int PESO_CLIENTE = 2;

	private PoliticaPrioridad() {
	}

	public static int calcularPuntaje(int riesgo, int afectacion, int severidad, TipoCliente tipoCliente) {
		return PESO_RIESGO * riesgo + PESO_AFECTACION * afectacion + PESO_SEVERIDAD * severidad
				+ PESO_CLIENTE * tipoCliente.getPeso();
	}

	public static boolean esCritica(int riesgo, int afectacion, int severidad, TipoCliente tipoCliente) {
		if (riesgo == MAXIMO || afectacion == MAXIMO || severidad == MAXIMO || tipoCliente.getPeso() == MAXIMO) {
			return true;
		}
		return calcularPuntaje(riesgo, afectacion, severidad, tipoCliente) >= UMBRAL_CRITICO;
	}

	public static boolean enRango(int valor) {
		return valor >= MINIMO && valor <= MAXIMO;
	}
}
