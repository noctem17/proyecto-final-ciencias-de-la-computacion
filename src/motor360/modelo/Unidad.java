package motor360.modelo;

import java.util.UUID;

public class Unidad {
	private final UUID id;

	private final String placa;

	private final TipoUnidad tipo;

	private EstadoUnidad estado;

	private Zona zona;

	private NivelDisponibilidad nivelDisponibilidad;

	public Unidad(String placa, TipoUnidad tipo, Zona zona, NivelDisponibilidad nivelDisponibilidad) {
		this.id = UUID.randomUUID();
		this.placa = placa;
		this.tipo = tipo;
		this.zona = zona;
		this.nivelDisponibilidad = nivelDisponibilidad;
		this.estado = EstadoUnidad.DISPONIBLE;
	}

	public UUID getId() {
		return id;
	}

	public String getPlaca() {
		return placa;
	}

	public TipoUnidad getTipo() {
		return tipo;
	}

	public EstadoUnidad getEstado() {
		return estado;
	}

	public void setEstado(EstadoUnidad estado) {
		this.estado = estado;
	}

	public Zona getZona() {
		return zona;
	}

	public void setZona(Zona zona) {
		this.zona = zona;
	}

	public NivelDisponibilidad getNivelDisponibilidad() {
		return nivelDisponibilidad;
	}

	public void setNivelDisponibilidad(NivelDisponibilidad nivelDisponibilidad) {
		this.nivelDisponibilidad = nivelDisponibilidad;
	}

	public boolean estaDisponible() {
		return estado == EstadoUnidad.DISPONIBLE;
	}

	@Override
	public String toString() {
		return placa + " - " + tipo + " (" + zona + ")";
	}
}
