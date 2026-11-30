package motor360.modelo;

import java.time.LocalDateTime;

public class Repuesto {
	private final String codigo;

	private final String nombre;

	private final LocalDateTime fechaIngreso;

	public Repuesto(String codigo, String nombre) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.fechaIngreso = LocalDateTime.now();
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public LocalDateTime getFechaIngreso() {
		return fechaIngreso;
	}

	@Override
	public String toString() {
		return codigo + " - " + nombre;
	}
}
