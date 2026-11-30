package motor360.vista;

import javax.swing.table.AbstractTableModel;

import motor360.estructuras.Secuencia;

public class ModeloTabla<T> extends AbstractTableModel {
	private static final long serialVersionUID = 1L;

	private final String[] columnas;

	private final ExtractorFila<T> extractor;

	private Secuencia<T> datos;

	public ModeloTabla(String[] columnas, ExtractorFila<T> extractor) {
		this.columnas = columnas;
		this.extractor = extractor;
		this.datos = null;
	}

	public void setDatos(Secuencia<T> datos) {
		this.datos = datos;
		fireTableDataChanged();
	}

	public T getElemento(int fila) {
		if (datos == null || fila < 0 || fila >= datos.tamano()) {
			return null;
		}
		return datos.obtener(fila);
	}

	@Override
	public int getRowCount() {
		return datos == null ? 0 : datos.tamano();
	}

	@Override
	public int getColumnCount() {
		return columnas.length;
	}

	@Override
	public String getColumnName(int columna) {
		return columnas[columna];
	}

	@Override
	public Object getValueAt(int fila, int columna) {
		Object[] valores = extractor.extraer(datos.obtener(fila), fila);
		return valores[columna];
	}
}
