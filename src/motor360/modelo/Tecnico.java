package motor360.modelo;

public class Tecnico {
	private final String identificacion;

	private final String nombre;

	private final Especialidad especialidad;

	private EstadoTecnico estado;

	private Zona zona;

	private Solicitud servicioActivo;

	public Tecnico(String identificacion, String nombre, Especialidad especialidad, Zona zona) {
		this.identificacion = identificacion;
		this.nombre = nombre;
		this.especialidad = especialidad;
		this.zona = zona;
		this.estado = EstadoTecnico.DISPONIBLE;
		this.servicioActivo = null;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public String getNombre() {
		return nombre;
	}

	public Especialidad getEspecialidad() {
		return especialidad;
	}

	public EstadoTecnico getEstado() {
		return estado;
	}

	public void setEstado(EstadoTecnico estado) {
		this.estado = estado;
	}

	public Zona getZona() {
		return zona;
	}

	public void setZona(Zona zona) {
		this.zona = zona;
	}

	public Solicitud getServicioActivo() {
		return servicioActivo;
	}

	public void setServicioActivo(Solicitud servicioActivo) {
		this.servicioActivo = servicioActivo;
	}

	public boolean tieneServicioActivo() {
		return servicioActivo != null;
	}

	@Override
	public String toString() {
		return nombre + " - " + especialidad + " (" + zona + ")";
	}
}
