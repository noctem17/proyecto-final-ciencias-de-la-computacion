package motor360.estructuras;

public class Pila<T> implements Secuencia<T> {
	private Nodo<T> cima;

	private int tamano;

	public Pila() {
		cima = null;
		tamano = 0;
	}

	public void apilar(T elemento) {
		Nodo<T> nuevo = new Nodo<>(elemento);
		nuevo.setSiguiente(cima);
		cima = nuevo;
		tamano++;
	}

	public T desapilar() {
		if (cima == null) {
			throw new IllegalStateException("La pila está vacía");
		}
		T dato = cima.getDato();
		cima = cima.getSiguiente();
		tamano--;
		return dato;
	}

	public T verCima() {
		return cima == null ? null : cima.getDato();
	}

	public void vaciar() {
		cima = null;
		tamano = 0;
	}

	@Override
	public T obtener(int posicion) {
		if (posicion < 0 || posicion >= tamano) {
			throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
		}
		Nodo<T> actual = cima;
		for (int i = 0; i < posicion; i++) {
			actual = actual.getSiguiente();
		}
		return actual.getDato();
	}

	@Override
	public int tamano() {
		return tamano;
	}

	@Override
	public boolean estaVacia() {
		return tamano == 0;
	}
}
