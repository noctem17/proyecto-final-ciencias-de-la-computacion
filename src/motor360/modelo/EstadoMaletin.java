package motor360.modelo;

public enum EstadoMaletin {
	DISPONIBLE("Disponible"),

	EN_USO("En uso"),

	EN_AUDITORIA("En auditoría");

	private final String nombre;

	EstadoMaletin(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
