package motor360.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

public abstract class PanelBase extends JPanel {
	private static final long serialVersionUID = 1L;

	protected PanelBase() {
		super(new BorderLayout(8, 8));
		setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
	}

	protected static JPanel crearFormulario(String titulo) {
		JPanel formulario = new JPanel(new GridBagLayout());
		formulario.setBorder(BorderFactory.createTitledBorder(titulo));
		return formulario;
	}

	protected static void agregarCampo(JPanel formulario, int fila, String etiqueta, JComponent campo) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = fila;
		c.anchor = GridBagConstraints.WEST;
		c.insets = new Insets(4, 4, 4, 4);
		formulario.add(new JLabel(etiqueta), c);
		c.gridx = 1;
		c.weightx = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(campo, c);
	}

	protected static void agregarFilaCompleta(JPanel formulario, int fila, JComponent componente) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = fila;
		c.gridwidth = 2;
		c.weightx = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		c.insets = new Insets(8, 4, 4, 4);
		formulario.add(componente, c);
	}

	protected static void agregarRelleno(JPanel formulario, int fila) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = fila;
		c.weighty = 1;
		formulario.add(new JLabel(), c);
	}

	protected static JTable crearTabla(ModeloTabla<?> modelo) {
		JTable tabla = new JTable(modelo);
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.setFillsViewportHeight(true);
		tabla.setRowHeight(22);
		tabla.getTableHeader().setReorderingAllowed(false);
		tabla.setDefaultRenderer(Object.class, new RenderizadorEstado());
		return tabla;
	}

	protected static JScrollPane envolver(JTable tabla, String titulo) {
		JScrollPane panel = new JScrollPane(tabla);
		panel.setBorder(BorderFactory.createTitledBorder(titulo));
		return panel;
	}

	protected static JPanel filaDe(JComponent... componentes) {
		JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
		for (JComponent componente : componentes) {
			fila.add(componente);
		}
		return fila;
	}
}
