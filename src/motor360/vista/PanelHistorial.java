package motor360.vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;

import motor360.estructuras.Secuencia;
import motor360.modelo.RegistroBitacora;
import motor360.modelo.Transaccion;

public class PanelHistorial extends PanelBase {
	private static final long serialVersionUID = 1L;

	private final JButton btnDeshacer;

	private final ModeloTabla<Transaccion> modeloDeshacer;

	private final ModeloTabla<RegistroBitacora> modeloBitacora;

	public PanelHistorial() {
		modeloDeshacer = new ModeloTabla<>(new String[] { "Posición", "Hora", "Transacción" },
				(t, i) -> new Object[] { i == 0 ? "CIMA" : String.valueOf(i + 1), Formato.hora(t.getFecha()),
						t.getDescripcion() });
		JTable tablaDeshacer = crearTabla(modeloDeshacer);
		tablaDeshacer.getColumnModel().getColumn(2).setPreferredWidth(600);

		modeloBitacora = new ModeloTabla<>(new String[] { "Fecha y hora", "Tipo", "Acción" },
				(r, i) -> new Object[] { Formato.fechaHora(r.getFecha()), r.getTipo(), r.getDescripcion() });
		JTable tablaBitacora = crearTabla(modeloBitacora);
		tablaBitacora.getColumnModel().getColumn(2).setPreferredWidth(600);

		btnDeshacer = new JButton("Deshacer última transacción (Ctrl+Z)");

		JPanel superior = new JPanel(new BorderLayout());
		superior.add(envolver(tablaDeshacer, "Pila de transacciones que se pueden deshacer (la cima se deshace primero)"),
				BorderLayout.CENTER);
		superior.add(filaDe(btnDeshacer), BorderLayout.SOUTH);

		JPanel centro = new JPanel(new GridLayout(2, 1, 0, 8));
		centro.add(superior);
		centro.add(envolver(tablaBitacora, "Historial reciente de acciones (la más reciente arriba)"));
		add(centro, BorderLayout.CENTER);
	}

	public void mostrarHistorial(Secuencia<Transaccion> pilaDeshacer, Secuencia<RegistroBitacora> bitacora) {
		modeloDeshacer.setDatos(pilaDeshacer);
		modeloBitacora.setDatos(bitacora);
	}

	public JButton getBtnDeshacer() {
		return btnDeshacer;
	}
}
