package motor360.vista;

@FunctionalInterface
public interface ExtractorFila<T> {
	Object[] extraer(T elemento, int posicion);
}
