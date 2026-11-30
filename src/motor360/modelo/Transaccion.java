package motor360.modelo;

import java.time.LocalDateTime;

public class Transaccion {
	private final String descripcion;

	private final LocalDateTime fecha;

	private final Reversion reversion;

	public Transaccion(String descripcion, Reversion reversion) {
		this.descripcion = descripcion;
		this.reversion = reversion;
		this.fecha = LocalDateTime.now();
	}

	public void deshacer() {
		reversion.revertir();
	}

	public String getDescripcion() {
		return descripcion;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}
}
