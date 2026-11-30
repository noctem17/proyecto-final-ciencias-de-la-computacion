package motor360.modelo;

public enum NivelDisponibilidad {
	ALTO("Alto"),

	MEDIO("Medio"),

	BAJO("Bajo");

	private final String nombre;

	NivelDisponibilidad(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
