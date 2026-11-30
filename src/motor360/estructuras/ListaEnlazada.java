package motor360.estructuras;

public class ListaEnlazada<T> implements Secuencia<T> {
	private Nodo<T> cabeza;

	private Nodo<T> ultimo;

	private int tamano;

	public ListaEnlazada() {
		cabeza = null;
		ultimo = null;
		tamano = 0;
	}

	public void agregar(T elemento) {
		Nodo<T> nuevo = new Nodo<>(elemento);
		if (cabeza == null) {
			cabeza = nuevo;
		} else {
			ultimo.setSiguiente(nuevo);
		}
		ultimo = nuevo;
		tamano++;
	}

	public void agregarAlInicio(T elemento) {
		Nodo<T> nuevo = new Nodo<>(elemento);
		nuevo.setSiguiente(cabeza);
		cabeza = nuevo;
		if (ultimo == null) {
			ultimo = nuevo;
		}
		tamano++;
	}

	public void insertarEn(int posicion, T elemento) {
		if (posicion < 0 || posicion > tamano) {
			throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
		}
		if (posicion == 0) {
			agregarAlInicio(elemento);
			return;
		}
		if (posicion == tamano) {
			agregar(elemento);
			return;
		}
		Nodo<T> anterior = nodoEn(posicion - 1);
		Nodo<T> nuevo = new Nodo<>(elemento);
		nuevo.setSiguiente(anterior.getSiguiente());
		anterior.setSiguiente(nuevo);
		tamano++;
	}

	@Override
	public T obtener(int posicion) {
		validarPosicion(posicion);
		return nodoEn(posicion).getDato();
	}

	public T eliminarEn(int posicion) {
		validarPosicion(posicion);
		Nodo<T> eliminado;
		if (posicion == 0) {
			eliminado = cabeza;
			cabeza = cabeza.getSiguiente();
			if (cabeza == null) {
				ultimo = null;
			}
		} else {
			Nodo<T> anterior = nodoEn(posicion - 1);
			eliminado = anterior.getSiguiente();
			anterior.setSiguiente(eliminado.getSiguiente());
			if (eliminado == ultimo) {
				ultimo = anterior;
			}
		}
		tamano--;
		return eliminado.getDato();
	}

	public boolean eliminar(T elemento) {
		int posicion = indiceDe(elemento);
		if (posicion < 0) {
			return false;
		}
		eliminarEn(posicion);
		return true;
	}

	public int indiceDe(T elemento) {
		Nodo<T> actual = cabeza;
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

	public boolean contiene(T elemento) {
		return indiceDe(elemento) >= 0;
	}

	public T buscar(Criterio<T> criterio) {
		Nodo<T> actual = cabeza;
		while (actual != null) {
			if (criterio.cumple(actual.getDato())) {
				return actual.getDato();
			}
			actual = actual.getSiguiente();
		}
		return null;
	}

	public ListaEnlazada<T> filtrar(Criterio<T> criterio) {
		ListaEnlazada<T> resultado = new ListaEnlazada<>();
		Nodo<T> actual = cabeza;
		while (actual != null) {
			if (criterio.cumple(actual.getDato())) {
				resultado.agregar(actual.getDato());
			}
			actual = actual.getSiguiente();
		}
		return resultado;
	}

	public int contar(Criterio<T> criterio) {
		int cantidad = 0;
		Nodo<T> actual = cabeza;
		while (actual != null) {
			if (criterio.cumple(actual.getDato())) {
				cantidad++;
			}
			actual = actual.getSiguiente();
		}
		return cantidad;
	}

	public void vaciar() {
		cabeza = null;
		ultimo = null;
		tamano = 0;
	}

	@Override
	public int tamano() {
		return tamano;
	}

	@Override
	public boolean estaVacia() {
		return tamano == 0;
	}

	private Nodo<T> nodoEn(int posicion) {
		Nodo<T> actual = cabeza;
		for (int i = 0; i < posicion; i++) {
			actual = actual.getSiguiente();
		}
		return actual;
	}

	private void validarPosicion(int posicion) {
		if (posicion < 0 || posicion >= tamano) {
			throw new IndexOutOfBoundsException("Posición inválida: " + posicion);
		}
	}
}
