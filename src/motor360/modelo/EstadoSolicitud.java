package motor360.modelo;

public enum EstadoSolicitud {
	PENDIENTE("Pendiente"),

	ASIGNADA("Asignada"),

	ATENDIDA("Atendida"),

	SOLUCIONADA("Solucionada");

	private final String nombre;

	EstadoSolicitud(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
