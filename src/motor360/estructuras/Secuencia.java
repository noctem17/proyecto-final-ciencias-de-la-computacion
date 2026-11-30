package motor360.estructuras;

public interface Secuencia<T> {
	int tamano();

	boolean estaVacia();

	T obtener(int posicion);
}
