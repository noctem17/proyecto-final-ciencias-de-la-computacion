package motor360.controlador;

import motor360.modelo.ReglaNegocioException;

@FunctionalInterface
public interface Operacion {
	String ejecutar() throws ReglaNegocioException;
}
