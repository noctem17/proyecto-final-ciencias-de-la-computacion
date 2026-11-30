package motor360.estructuras;

public class Cola<T> implements Secuencia<T> {
	private Nodo<T> frente;

	private Nodo<T> fin;

	private int tamano;

	public Cola() {
		frente = null;
		fin = null;
		tamano = 0;
	}

	public void encolar(T elemento) {
		Nodo<T> nuevo = new Nodo<>(elemento);
		if (fin == null) {
			frente = nuevo;
		} else {
			fin.setSiguiente(nuevo);
		}
		fin = nuevo;
		tamano++;
	}

	public T desencolar() {
		if (frente == null) {
			throw new IllegalStateException("La cola está vacía");
		}
		T dato = frente.getDato();
		frente = frente.getSiguiente();
		if (frente == null) {
			fin = null;
		}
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
		if (actual == fin) {
			fin = anterior;
		}
		tamano--;
		return true;
	}

	public int indiceDe(T elemento) {
		Nodo<T> actual = frente;
		int posicion = 0;
		while (actual != null) {
			if (actual.getDato() == elemento) {
				return posicion;
			}
			actual = actual.getSiguiente();
			posicion++;
		}
		return -1;
	}

	public void reinsertarEn(int posicion, T elemento) {
		if (posicion < 0 || posicion > tamano) {
			throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
		}
		if (posicion == tamano) {
			encolar(elemento);
			return;
		}
		Nodo<T> nuevo = new Nodo<>(elemento);
		if (posicion == 0) {
			nuevo.setSiguiente(frente);
			frente = nuevo;
		} else {
			Nodo<T> anterior = frente;
			for (int i = 0; i < posicion - 1; i++) {
				anterior = anterior.getSiguiente();
			}
			nuevo.setSiguiente(anterior.getSiguiente());
			anterior.setSiguiente(nuevo);
		}
		tamano++;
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
