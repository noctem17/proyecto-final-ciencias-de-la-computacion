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
import motor360.modelo.Especialidad;
import motor360.modelo.EstadoTecnico;
import motor360.modelo.Tecnico;
import motor360.modelo.Zona;

public class PanelTecnicos extends PanelBase {
	private static final long serialVersionUID = 1L;

	private final JTextField txtIdentificacion;

	private final JTextField txtNombre;

	private final JComboBox<Especialidad> cmbEspecialidad;

	private final JComboBox<Zona> cmbZona;

	private final JButton btnRegistrar;

	private final JComboBox<EstadoTecnico> cmbNuevoEstado;

	private final JButton btnCambiarEstado;

	private final ModeloTabla<Tecnico> modelo;

	private final JTable tabla;

	public PanelTecnicos() {
		txtIdentificacion = new JTextField(12);
		txtNombre = new JTextField(12);
		cmbEspecialidad = new JComboBox<>(Especialidad.values());
		cmbZona = new JComboBox<>(Zona.values());
		btnRegistrar = new JButton("Registrar técnico");

		JPanel formulario = crearFormulario("Nuevo técnico");
		agregarCampo(formulario, 0, "Identificación:", txtIdentificacion);
		agregarCampo(formulario, 1, "Nombre completo:", txtNombre);
		agregarCampo(formulario, 2, "Especialidad:", cmbEspecialidad);
		agregarCampo(formulario, 3, "Sector de patrullaje:", cmbZona);
		agregarFilaCompleta(formulario, 4, btnRegistrar);
		agregarRelleno(formulario, 5);
		formulario.setPreferredSize(new Dimension(300, 0));

		modelo = new ModeloTabla<>(
				new String[] { "Identificación", "Nombre", "Especialidad", "Estado", "Sector", "Servicio activo" },
				(t, i) -> new Object[] { t.getIdentificacion(), t.getNombre(), t.getEspecialidad(), t.getEstado(),
						t.getZona(), t.tieneServicioActivo() ? t.getServicioActivo().getCodigo() : "-" });
		tabla = crearTabla(modelo);

		cmbNuevoEstado = new JComboBox<>(new EstadoTecnico[] { EstadoTecnico.DISPONIBLE, EstadoTecnico.FUERA_DE_TURNO });
		btnCambiarEstado = new JButton("Cambiar estado");

		add(formulario, BorderLayout.WEST);
		add(envolver(tabla, "Personal técnico"), BorderLayout.CENTER);
		add(filaDe(new JLabel("Técnico seleccionado -> nuevo estado:"), cmbNuevoEstado, btnCambiarEstado),
				BorderLayout.SOUTH);
	}

	public void mostrarTecnicos(Secuencia<Tecnico> tecnicos) {
		modelo.setDatos(tecnicos);
	}

	public Tecnico getTecnicoSeleccionado() {
		return modelo.getElemento(tabla.getSelectedRow());
	}

	public void limpiarFormulario() {
		txtIdentificacion.setText("");
		txtNombre.setText("");
		cmbEspecialidad.setSelectedIndex(0);
		cmbZona.setSelectedIndex(0);
		txtIdentificacion.requestFocusInWindow();
	}

	public String getIdentificacion() {
		return txtIdentificacion.getText();
	}

	public String getNombre() {
		return txtNombre.getText();
	}

	public Especialidad getEspecialidad() {
		return (Especialidad) cmbEspecialidad.getSelectedItem();
	}

	public Zona getZona() {
		return (Zona) cmbZona.getSelectedItem();
	}

	public EstadoTecnico getNuevoEstado() {
		return (EstadoTecnico) cmbNuevoEstado.getSelectedItem();
	}

	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}

	public JButton getBtnCambiarEstado() {
		return btnCambiarEstado;
	}
}
