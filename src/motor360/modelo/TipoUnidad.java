package motor360.modelo;

public enum TipoUnidad {
	GRUA("Grúa"),

	MOTOCICLETA("Motocicleta de respuesta rápida"),

	UTILITARIO("Vehículo utilitario"),

	COCHE_LIGERO("Coche ligero");

	private final String nombre;

	TipoUnidad(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
