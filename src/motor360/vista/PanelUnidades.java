package motor360.vista;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

import motor360.estructuras.Secuencia;
import motor360.modelo.EstadoUnidad;
import motor360.modelo.NivelDisponibilidad;
import motor360.modelo.TipoUnidad;
import motor360.modelo.Unidad;
import motor360.modelo.Zona;

public class PanelUnidades extends PanelBase {
	private static final long serialVersionUID = 1L;

	private final JTextField txtPlaca;

	private final JComboBox<TipoUnidad> cmbTipo;

	private final JComboBox<Zona> cmbZona;

	private final JComboBox<NivelDisponibilidad> cmbNivel;

	private final JButton btnRegistrar;

	private final JComboBox<EstadoUnidad> cmbNuevoEstado;

	private final JButton btnCambiarEstado;

	private final JComboBox<NivelDisponibilidad> cmbNuevoNivel;

	private final JButton btnCambiarNivel;

	private final ModeloTabla<Unidad> modelo;

	private final JTable tabla;

	public PanelUnidades() {
		txtPlaca = new JTextField(12);
		cmbTipo = new JComboBox<>(TipoUnidad.values());
		cmbZona = new JComboBox<>(Zona.values());
		cmbNivel = new JComboBox<>(NivelDisponibilidad.values());
		btnRegistrar = new JButton("Registrar unidad");

		JPanel formulario = crearFormulario("Nueva unidad móvil");
		agregarCampo(formulario, 0, "Placa:", txtPlaca);
		agregarCampo(formulario, 1, "Categoría:", cmbTipo);
		agregarCampo(formulario, 2, "Zona de operación:", cmbZona);
		agregarCampo(formulario, 3, "Nivel de disponibilidad:", cmbNivel);
		agregarFilaCompleta(formulario, 4, btnRegistrar);
		agregarFilaCompleta(formulario, 5, new JLabel("<html>El UUID se genera automáticamente.</html>"));
		agregarRelleno(formulario, 6);
		formulario.setPreferredSize(new Dimension(300, 0));

		modelo = new ModeloTabla<>(
				new String[] { "UUID", "Placa", "Categoría", "Estatus", "Zona", "Nivel de disponibilidad" },
				(u, i) -> new Object[] { u.getId(), u.getPlaca(), u.getTipo(), u.getEstado(), u.getZona(),
						u.getNivelDisponibilidad() });
		tabla = crearTabla(modelo);
		tabla.getColumnModel().getColumn(0).setPreferredWidth(260);

		cmbNuevoEstado = new JComboBox<>(new EstadoUnidad[] { EstadoUnidad.DISPONIBLE, EstadoUnidad.MANTENIMIENTO });
		btnCambiarEstado = new JButton("Cambiar estatus");
		cmbNuevoNivel = new JComboBox<>(NivelDisponibilidad.values());
		btnCambiarNivel = new JButton("Cambiar nivel");

		JPanel acciones = filaDe(new JLabel("Unidad seleccionada -> nuevo estatus:"), cmbNuevoEstado,
				btnCambiarEstado, new JLabel("   nuevo nivel:"), cmbNuevoNivel, btnCambiarNivel);

		add(formulario, BorderLayout.WEST);
		add(envolver(tabla, "Inventario de unidades móviles"), BorderLayout.CENTER);
		add(acciones, BorderLayout.SOUTH);
	}

	public void mostrarUnidades(Secuencia<Unidad> unidades) {
		modelo.setDatos(unidades);
	}

	public Unidad getUnidadSeleccionada() {
		return modelo.getElemento(tabla.getSelectedRow());
	}

	public void limpiarFormulario() {
		txtPlaca.setText("");
		cmbTipo.setSelectedIndex(0);
		cmbZona.setSelectedIndex(0);
		cmbNivel.setSelectedIndex(0);
		txtPlaca.requestFocusInWindow();
	}

	public String getPlaca() {
		return txtPlaca.getText();
	}

	public TipoUnidad getTipo() {
		return (TipoUnidad) cmbTipo.getSelectedItem();
	}

	public Zona getZona() {
		return (Zona) cmbZona.getSelectedItem();
	}

	public NivelDisponibilidad getNivel() {
		return (NivelDisponibilidad) cmbNivel.getSelectedItem();
	}

	public EstadoUnidad getNuevoEstado() {
		return (EstadoUnidad) cmbNuevoEstado.getSelectedItem();
	}

	public NivelDisponibilidad getNuevoNivel() {
		return (NivelDisponibilidad) cmbNuevoNivel.getSelectedItem();
	}

	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}

	public JButton getBtnCambiarEstado() {
		return btnCambiarEstado;
	}

	public JButton getBtnCambiarNivel() {
		return btnCambiarNivel;
	}
}
