package motor360.modelo;

public enum EstadoTecnico {
	DISPONIBLE("Libre"),

	EN_SERVICIO("En atención de siniestro"),

	FUERA_DE_TURNO("Fuera de turno");

	private final String nombre;

	EstadoTecnico(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
