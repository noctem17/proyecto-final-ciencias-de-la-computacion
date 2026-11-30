package motor360.estructuras;

@FunctionalInterface
public interface Criterio<T> {
	boolean cumple(T elemento);
}
