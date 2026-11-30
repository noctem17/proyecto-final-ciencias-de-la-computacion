package motor360.modelo;

public enum EstadoUnidad {
	DISPONIBLE("Disponible"),

	ASIGNADA("Asignada"),

	MANTENIMIENTO("En mantenimiento");

	private final String nombre;

	EstadoUnidad(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
