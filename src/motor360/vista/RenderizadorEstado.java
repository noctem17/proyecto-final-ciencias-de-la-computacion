package motor360.vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class RenderizadorEstado extends DefaultTableCellRenderer {
	private static final long serialVersionUID = 1L;

	public static final Color VERDE = new Color(0, 128, 0);

	public static final Color NARANJA = new Color(200, 110, 0);

	public static final Color ROJO = new Color(180, 0, 0);

	private static final String[] TEXTOS_VERDES = { "Disponible", "Libre" };

	private static final String[] TEXTOS_NARANJAS = { "Asignada", "En atención de siniestro", "En uso", "Atendida" };

	private static final String[] TEXTOS_ROJOS = { "En mantenimiento", "Fuera de turno", "En auditoría", "CRÍTICA" };

	public RenderizadorEstado() {
		super();
	}

	@Override
	public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada, boolean foco,
			int fila, int columna) {
		Component celda = super.getTableCellRendererComponent(tabla, valor, seleccionada, foco, fila, columna);
		Color color = colorPara(valor == null ? "" : valor.toString());
		if (color == null) {
			celda.setFont(celda.getFont().deriveFont(Font.PLAIN));
			if (!seleccionada) {
				celda.setForeground(tabla.getForeground());
			}
		} else {
			celda.setFont(celda.getFont().deriveFont(Font.BOLD));
			if (!seleccionada) {
				celda.setForeground(color);
			}
		}
		return celda;
	}

	private static Color colorPara(String texto) {
		if (esta(texto, TEXTOS_VERDES)) {
			return VERDE;
		}
		if (esta(texto, TEXTOS_NARANJAS)) {
			return NARANJA;
		}
		if (esta(texto, TEXTOS_ROJOS)) {
			return ROJO;
		}
		return null;
	}

	private static boolean esta(String texto, String[] textos) {
		for (String t : textos) {
			if (t.equals(texto)) {
				return true;
			}
		}
		return false;
	}
}
