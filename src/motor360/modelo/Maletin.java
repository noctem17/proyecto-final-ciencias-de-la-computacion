package motor360.modelo;

public class Maletin {
	private final String codigo;

	private final String contenido;

	private EstadoMaletin estado;

	private int auditorias;

	private int piezasReemplazadas;

	public Maletin(String codigo, String contenido) {
		this.codigo = codigo;
		this.contenido = contenido;
		this.estado = EstadoMaletin.DISPONIBLE;
		this.auditorias = 0;
		this.piezasReemplazadas = 0;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getContenido() {
		return contenido;
	}

	public EstadoMaletin getEstado() {
		return estado;
	}

	public void setEstado(EstadoMaletin estado) {
		this.estado = estado;
	}

	public int getAuditorias() {
		return auditorias;
	}

	public void setAuditorias(int auditorias) {
		this.auditorias = auditorias;
	}

	public int getPiezasReemplazadas() {
		return piezasReemplazadas;
	}

	public void setPiezasReemplazadas(int piezasReemplazadas) {
		this.piezasReemplazadas = piezasReemplazadas;
	}

	@Override
	public String toString() {
		return codigo + " - " + contenido;
	}
}
