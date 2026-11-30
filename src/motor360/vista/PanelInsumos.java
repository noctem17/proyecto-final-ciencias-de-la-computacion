package motor360.vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

import motor360.estructuras.Secuencia;
import motor360.modelo.Maletin;
import motor360.modelo.Repuesto;

public class PanelInsumos extends PanelBase {
	private static final long serialVersionUID = 1L;

	private final JTextField txtCodigoMaletin;

	private final JTextField txtContenidoMaletin;

	private final JButton btnRegistrarMaletin;

	private final JCheckBox chkReemplazarPieza;

	private final JButton btnAuditar;

	private final JTextField txtRepuesto;

	private final JButton btnApilarRepuesto;

	private final JButton btnDespacharRepuesto;

	private final ModeloTabla<Maletin> modeloMaletines;

	private final ModeloTabla<Maletin> modeloAuditoria;

	private final ModeloTabla<Repuesto> modeloRepuestos;

	public PanelInsumos() {
		txtCodigoMaletin = new JTextField(8);
		txtContenidoMaletin = new JTextField(18);
		btnRegistrarMaletin = new JButton("Registrar maletín");
		modeloMaletines = new ModeloTabla<>(
				new String[] { "Código", "Contenido", "Estado", "Auditorías", "Piezas reemplazadas" },
				(m, i) -> new Object[] { m.getCodigo(), m.getContenido(), m.getEstado(), m.getAuditorias(),
						m.getPiezasReemplazadas() });
		JPanel inventario = new JPanel(new BorderLayout());
		inventario.add(filaDe(new JLabel("Código:"), txtCodigoMaletin, new JLabel("Contenido:"), txtContenidoMaletin,
				btnRegistrarMaletin), BorderLayout.NORTH);
		inventario.add(envolver(crearTabla(modeloMaletines), "Inventario de maletines de respuesta rápida"),
				BorderLayout.CENTER);

		chkReemplazarPieza = new JCheckBox("Reemplazar una pieza con el repuesto de la cima");
		btnAuditar = new JButton("Auditar maletín de la cima");
		modeloAuditoria = new ModeloTabla<>(new String[] { "Posición", "Código", "Contenido", "Estado" },
				(m, i) -> new Object[] { i == 0 ? "CIMA" : String.valueOf(i + 1), m.getCodigo(), m.getContenido(),
						m.getEstado() });
		JPanel auditoria = new JPanel(new BorderLayout());
		auditoria.add(envolver(crearTabla(modeloAuditoria), "Pila de auditoría (se revisa primero el último apilado)"),
				BorderLayout.CENTER);
		auditoria.add(filaDe(btnAuditar, chkReemplazarPieza), BorderLayout.SOUTH);

		txtRepuesto = new JTextField(16);
		btnApilarRepuesto = new JButton("Apilar repuesto");
		btnDespacharRepuesto = new JButton("Despachar repuesto de la cima");
		modeloRepuestos = new ModeloTabla<>(new String[] { "Posición", "Código", "Repuesto", "Ingreso" },
				(r, i) -> new Object[] { i == 0 ? "CIMA" : String.valueOf(i + 1), r.getCodigo(), r.getNombre(),
						Formato.hora(r.getFechaIngreso()) });
		JPanel repuestos = new JPanel(new BorderLayout());
		repuestos.add(envolver(crearTabla(modeloRepuestos), "Pila de repuestos de alta rotación (último en entrar, primero en salir)"),
				BorderLayout.CENTER);
		repuestos.add(filaDe(new JLabel("Repuesto:"), txtRepuesto, btnApilarRepuesto, btnDespacharRepuesto),
				BorderLayout.SOUTH);

		JPanel pilas = new JPanel(new GridLayout(2, 1, 0, 8));
		pilas.add(auditoria);
		pilas.add(repuestos);

		JPanel centro = new JPanel(new GridLayout(1, 2, 8, 0));
		centro.add(inventario);
		centro.add(pilas);
		add(centro, BorderLayout.CENTER);
	}

	public void mostrarInsumos(Secuencia<Maletin> maletines, Secuencia<Maletin> auditoria,
			Secuencia<Repuesto> repuestos) {
		modeloMaletines.setDatos(maletines);
		modeloAuditoria.setDatos(auditoria);
		modeloRepuestos.setDatos(repuestos);
	}

	public void limpiarMaletin() {
		txtCodigoMaletin.setText("");
		txtContenidoMaletin.setText("");
	}

	public void limpiarRepuesto() {
		txtRepuesto.setText("");
	}

	public String getCodigoMaletin() {
		return txtCodigoMaletin.getText();
	}

	public String getContenidoMaletin() {
		return txtContenidoMaletin.getText();
	}

	public boolean isReemplazarPieza() {
		return chkReemplazarPieza.isSelected();
	}

	public String getNombreRepuesto() {
		return txtRepuesto.getText();
	}

	public JButton getBtnRegistrarMaletin() {
		return btnRegistrarMaletin;
	}

	public JButton getBtnAuditar() {
		return btnAuditar;
	}

	public JButton getBtnApilarRepuesto() {
		return btnApilarRepuesto;
	}

	public JButton getBtnDespacharRepuesto() {
		return btnDespacharRepuesto;
	}
}
