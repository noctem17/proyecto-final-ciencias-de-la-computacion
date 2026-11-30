package motor360.modelo;

public enum Especialidad {
	MECANICA("Mecánica general"),

	ELECTRICIDAD("Electricidad y baterías"),

	LLANTAS("Llantas y pinchazos"),

	REMOLQUE("Remolque con grúa"),

	CERRAJERIA("Cerrajería vehicular"),

	COMBUSTIBLE("Entrega de combustible"),

	DIAGNOSTICO("Diagnóstico preventivo");

	private final String nombre;

	Especialidad(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
