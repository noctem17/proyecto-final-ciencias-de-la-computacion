package motor360.modelo;

public enum Zona {
	NORTE("Norte"),

	SUR("Sur"),

	ORIENTE("Oriente"),

	OCCIDENTE("Occidente"),

	CENTRO("Centro"),

	PERIFERIA("Periferia");

	private final String nombre;

	Zona(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
