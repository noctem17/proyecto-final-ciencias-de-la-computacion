package motor360.estructuras;

public class ColaPrioridad<T extends Comparable<T>> implements Secuencia<T> {
	private Nodo<T> frente;

	private int tamano;

	public ColaPrioridad() {
		frente = null;
		tamano = 0;
	}

	public void insertar(T elemento) {
		Nodo<T> nuevo = new Nodo<>(elemento);
		if (frente == null || elemento.compareTo(frente.getDato()) < 0) {
			nuevo.setSiguiente(frente);
			frente = nuevo;
		} else {
			Nodo<T> actual = frente;
			while (actual.getSiguiente() != null
					&& actual.getSiguiente().getDato().compareTo(elemento) <= 0) {
				actual = actual.getSiguiente();
			}
			nuevo.setSiguiente(actual.getSiguiente());
			actual.setSiguiente(nuevo);
		}
		tamano++;
	}

	public T extraer() {
		if (frente == null) {
			throw new IllegalStateException("La cola de prioridad está vacía");
		}
		T dato = frente.getDato();
		frente = frente.getSiguiente();
		tamano--;
		return dato;
	}

	public T verFrente() {
		return frente == null ? null : frente.getDato();
	}

	public boolean eliminar(T elemento) {
		Nodo<T> anterior = null;
		Nodo<T> actual = frente;
		while (actual != null && actual.getDato() != elemento) {
			anterior = actual;
			actual = actual.getSiguiente();
		}
		if (actual == null) {
			return false;
		}
		if (anterior == null) {
			frente = actual.getSiguiente();
		} else {
			anterior.setSiguiente(actual.getSiguiente());
		}
		tamano--;
		return true;
	}

	public boolean contiene(T elemento) {
		Nodo<T> actual = frente;
		while (actual != null) {
			if (actual.getDato() == elemento) {
				return true;
			}
			actual = actual.getSiguiente();
		}
		return false;
	}

	@Override
	public T obtener(int posicion) {
		if (posicion < 0 || posicion >= tamano) {
			throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
		}
		Nodo<T> actual = frente;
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
