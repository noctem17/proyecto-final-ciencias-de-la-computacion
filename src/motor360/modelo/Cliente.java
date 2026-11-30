package motor360.modelo;

public class Cliente {
	private final String documento;

	private final String nombre;

	private final String telefono;

	private final TipoCliente tipo;

	public Cliente(String documento, String nombre, String telefono, TipoCliente tipo) {
		this.documento = documento;
		this.nombre = nombre;
		this.telefono = telefono;
		this.tipo = tipo;
	}

	public String getDocumento() {
		return documento;
	}

	public String getNombre() {
		return nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public TipoCliente getTipo() {
		return tipo;
	}

	@Override
	public String toString() {
		return nombre + " [" + documento + "] - " + tipo;
	}
}
