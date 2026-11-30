package motor360.modelo;

public enum TipoIncidente {
	AVERIA_MECANICA("Avería mecánica"),

	PINCHAZO("Pinchazo"),

	BATERIA("Recarga de batería"),

	REMOLQUE("Remolque con grúa"),

	CERRAJERIA("Cerrajería vehicular"),

	COMBUSTIBLE("Entrega de combustible"),

	DIAGNOSTICO("Diagnóstico preventivo");

	private final String nombre;

	TipoIncidente(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
