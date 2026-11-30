package motor360.modelo;

import java.time.LocalDateTime;

public class Solicitud implements Comparable<Solicitud> {
	private final String codigo;

	private final long numeroLlegada;

	private final Cliente cliente;

	private final TipoIncidente tipoIncidente;

	private final Zona zona;

	private final String ubicacion;

	private final String descripcion;

	private final int nivelRiesgo;

	private final int afectacionVial;

	private final int severidad;

	private final int puntaje;

	private final LocalDateTime fechaRegistro;

	private boolean prioritaria;

	private boolean escaladaManualmente;

	private EstadoSolicitud estado;

	private Unidad unidad;

	private Tecnico tecnico;

	private Maletin maletin;

	private LocalDateTime fechaSolucion;

	public Solicitud(String codigo, long numeroLlegada, Cliente cliente, TipoIncidente tipoIncidente, Zona zona,
			String ubicacion, String descripcion, int nivelRiesgo, int afectacionVial, int severidad) {
		this.codigo = codigo;
		this.numeroLlegada = numeroLlegada;
		this.cliente = cliente;
		this.tipoIncidente = tipoIncidente;
		this.zona = zona;
		this.ubicacion = ubicacion;
		this.descripcion = descripcion;
		this.nivelRiesgo = nivelRiesgo;
		this.afectacionVial = afectacionVial;
		this.severidad = severidad;
		this.puntaje = PoliticaPrioridad.calcularPuntaje(nivelRiesgo, afectacionVial, severidad, cliente.getTipo());
		this.fechaRegistro = LocalDateTime.now();
		this.estado = EstadoSolicitud.PENDIENTE;
		this.prioritaria = false;
		this.escaladaManualmente = false;
	}

	@Override
	public int compareTo(Solicitud otra) {
		if (this.puntaje != otra.puntaje) {
			return otra.puntaje - this.puntaje;
		}
		return Long.compare(this.numeroLlegada, otra.numeroLlegada);
	}

	public boolean tieneRecursosAsignados() {
		return unidad != null && tecnico != null;
	}

	public String getCodigo() {
		return codigo;
	}

	public long getNumeroLlegada() {
		return numeroLlegada;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public TipoIncidente getTipoIncidente() {
		return tipoIncidente;
	}

	public Zona getZona() {
		return zona;
	}

	public String getUbicacion() {
		return ubicacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public int getNivelRiesgo() {
		return nivelRiesgo;
	}

	public int getAfectacionVial() {
		return afectacionVial;
	}

	public int getSeveridad() {
		return severidad;
	}

	public int getPuntaje() {
		return puntaje;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public boolean isPrioritaria() {
		return prioritaria;
	}

	public void setPrioritaria(boolean prioritaria) {
		this.prioritaria = prioritaria;
	}

	public boolean isEscaladaManualmente() {
		return escaladaManualmente;
	}

	public void setEscaladaManualmente(boolean escaladaManualmente) {
		this.escaladaManualmente = escaladaManualmente;
	}

	public EstadoSolicitud getEstado() {
		return estado;
	}

	public void setEstado(EstadoSolicitud estado) {
		this.estado = estado;
	}

	public Unidad getUnidad() {
		return unidad;
	}

	public void setUnidad(Unidad unidad) {
		this.unidad = unidad;
	}

	public Tecnico getTecnico() {
		return tecnico;
	}

	public void setTecnico(Tecnico tecnico) {
		this.tecnico = tecnico;
	}

	public Maletin getMaletin() {
		return maletin;
	}

	public void setMaletin(Maletin maletin) {
		this.maletin = maletin;
	}

	public LocalDateTime getFechaSolucion() {
		return fechaSolucion;
	}

	public void setFechaSolucion(LocalDateTime fechaSolucion) {
		this.fechaSolucion = fechaSolucion;
	}

	@Override
	public String toString() {
		return codigo + " - " + tipoIncidente + " - " + cliente.getNombre() + " (puntaje " + puntaje + ")";
	}
}
