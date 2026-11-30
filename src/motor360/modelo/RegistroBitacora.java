package motor360.modelo;

import java.time.LocalDateTime;

public class RegistroBitacora {
	private final LocalDateTime fecha;

	private final String tipo;

	private final String descripcion;

	public RegistroBitacora(String tipo, String descripcion) {
		this.fecha = LocalDateTime.now();
		this.tipo = tipo;
		this.descripcion = descripcion;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public String getTipo() {
		return tipo;
	}

	public String getDescripcion() {
		return descripcion;
	}
}
