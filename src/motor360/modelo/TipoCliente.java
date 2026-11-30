package motor360.modelo;

public enum TipoCliente {
	PARTICULAR("Conductor particular", 1),

	ASEGURADORA("Compañía de seguros", 2),

	FLOTA("Flota de transporte", 3),

	TRANSPORTE_PUBLICO("Transporte público de pasajeros", 4),

	EMERGENCIA("Vehículo de emergencia", 5);

	private final String nombre;

	private final int peso;

	TipoCliente(String nombre, int peso) {
		this.nombre = nombre;
		this.peso = peso;
	}

	public int getPeso() {
		return peso;
	}

	@Override
	public String toString() {
		return nombre;
	}
}
