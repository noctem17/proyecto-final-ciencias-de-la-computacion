package motor360.vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import motor360.estructuras.Secuencia;
import motor360.modelo.Cliente;
import motor360.modelo.Solicitud;
import motor360.modelo.TipoIncidente;
import motor360.modelo.Zona;

public class PanelSolicitudes extends PanelBase {
	private static final long serialVersionUID = 1L;

	private static final String[] COLUMNAS = { "Pos.", "Código", "Turno", "Cliente", "Tipo de cliente", "Incidente",
			"Zona", "Riesgo", "Afectación", "Severidad", "Puntaje", "Registro", "Origen" };

	private final JComboBox<Cliente> cmbCliente;

	private final JComboBox<TipoIncidente> cmbIncidente;

	private final JComboBox<Zona> cmbZona;

	private final JTextField txtUbicacion;

	private final JTextField txtDescripcion;

	private final JSpinner spnRiesgo;

	private final JSpinner spnAfectacion;

	private final JSpinner spnSeveridad;

	private final JLabel lblVistaPrevia;

	private final JButton btnRegistrar;

	private final JLabel lblSiguiente;

	private final JButton btnEscalar;

	private final JButton btnDespachar;

	private final ModeloTabla<Solicitud> modeloPrioritaria;

	private final ModeloTabla<Solicitud> modeloRegular;

	private final JTable tablaRegular;

	public PanelSolicitudes() {
		cmbCliente = new JComboBox<>();
		cmbIncidente = new JComboBox<>(TipoIncidente.values());
		cmbZona = new JComboBox<>(Zona.values());
		txtUbicacion = new JTextField(14);
		txtDescripcion = new JTextField(14);
		spnRiesgo = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
		spnAfectacion = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
		spnSeveridad = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
		lblVistaPrevia = new JLabel(" ");
		lblVistaPrevia.setFont(lblVistaPrevia.getFont().deriveFont(Font.BOLD));
		btnRegistrar = new JButton("Registrar solicitud");

		JPanel formulario = crearFormulario("Nueva solicitud de asistencia");
		agregarCampo(formulario, 0, "Cliente:", cmbCliente);
		agregarCampo(formulario, 1, "Incidente:", cmbIncidente);
		agregarCampo(formulario, 2, "Zona:", cmbZona);
		agregarCampo(formulario, 3, "Ubicación:", txtUbicacion);
		agregarCampo(formulario, 4, "Descripción:", txtDescripcion);
		agregarCampo(formulario, 5, "Nivel de riesgo (1-5):", spnRiesgo);
		agregarCampo(formulario, 6, "Afectación vial (1-5):", spnAfectacion);
		agregarCampo(formulario, 7, "Severidad (1-5):", spnSeveridad);
		agregarFilaCompleta(formulario, 8, lblVistaPrevia);
		agregarFilaCompleta(formulario, 9, btnRegistrar);
		agregarFilaCompleta(formulario, 10, new JLabel("<html>Puntaje = 3·riesgo + 2·afectación + 2·severidad"
				+ " + 2·peso del cliente. Es crítica si el puntaje es 25 o más, o si algún factor vale 5.</html>"));
		agregarRelleno(formulario, 11);
		formulario.setPreferredSize(new Dimension(320, 0));

		modeloPrioritaria = new ModeloTabla<>(COLUMNAS, PanelSolicitudes::filaSolicitud);
		modeloRegular = new ModeloTabla<>(COLUMNAS, PanelSolicitudes::filaSolicitud);
		JTable tablaPrioritaria = crearTabla(modeloPrioritaria);
		tablaRegular = crearTabla(modeloRegular);

		JPanel colas = new JPanel(new GridLayout(2, 1, 0, 8));
		colas.add(envolver(tablaPrioritaria, "Cola prioritaria (casos críticos, mayor puntaje primero)"));
		colas.add(envolver(tablaRegular, "Cola regular (estricto orden de llegada)"));

		lblSiguiente = new JLabel(" ");
		lblSiguiente.setFont(lblSiguiente.getFont().deriveFont(Font.BOLD));
		btnEscalar = new JButton("Escalar seleccionada a prioritaria");
		btnDespachar = new JButton("Despachar siguiente...");

		JPanel acciones = new JPanel(new BorderLayout());
		acciones.add(filaDe(lblSiguiente), BorderLayout.NORTH);
		acciones.add(filaDe(btnDespachar, btnEscalar), BorderLayout.SOUTH);

		add(formulario, BorderLayout.WEST);
		add(colas, BorderLayout.CENTER);
		add(acciones, BorderLayout.SOUTH);
	}

	private static Object[] filaSolicitud(Solicitud s, int posicion) {
		return new Object[] { posicion + 1, s.getCodigo(), s.getNumeroLlegada(), s.getCliente().getNombre(),
				s.getCliente().getTipo(), s.getTipoIncidente(), s.getZona(), s.getNivelRiesgo(),
				s.getAfectacionVial(), s.getSeveridad(), s.getPuntaje(), Formato.hora(s.getFechaRegistro()),
				s.isEscaladaManualmente() ? "Escalada manual" : (s.isPrioritaria() ? "CRÍTICA" : "Ordinaria") };
	}

	public void mostrarColas(Secuencia<Solicitud> prioritaria, Secuencia<Solicitud> regular) {
		modeloPrioritaria.setDatos(prioritaria);
		modeloRegular.setDatos(regular);
	}

	public void mostrarClientes(Secuencia<Cliente> clientes) {
		Object anterior = cmbCliente.getSelectedItem();
		cmbCliente.removeAllItems();
		for (int i = 0; i < clientes.tamano(); i++) {
			cmbCliente.addItem(clientes.obtener(i));
		}
		if (anterior != null) {
			cmbCliente.setSelectedItem(anterior);
		}
	}

	public void setSiguiente(String texto) {
		lblSiguiente.setText(texto);
	}

	public void setVistaPrevia(String texto) {
		lblVistaPrevia.setText(texto);
	}

	public Solicitud getSolicitudRegularSeleccionada() {
		return modeloRegular.getElemento(tablaRegular.getSelectedRow());
	}

	public void limpiarFormulario() {
		txtUbicacion.setText("");
		txtDescripcion.setText("");
		spnRiesgo.setValue(1);
		spnAfectacion.setValue(1);
		spnSeveridad.setValue(1);
		cmbIncidente.setSelectedIndex(0);
		cmbZona.setSelectedIndex(0);
	}

	public Cliente getCliente() {
		return (Cliente) cmbCliente.getSelectedItem();
	}

	public TipoIncidente getIncidente() {
		return (TipoIncidente) cmbIncidente.getSelectedItem();
	}

	public Zona getZona() {
		return (Zona) cmbZona.getSelectedItem();
	}

	public String getUbicacion() {
		return txtUbicacion.getText();
	}

	public String getDescripcion() {
		return txtDescripcion.getText();
	}

	public int getRiesgo() {
		return (Integer) spnRiesgo.getValue();
	}

	public int getAfectacion() {
		return (Integer) spnAfectacion.getValue();
	}

	public int getSeveridad() {
		return (Integer) spnSeveridad.getValue();
	}

	public JComboBox<Cliente> getCmbCliente() {
		return cmbCliente;
	}

	public JSpinner getSpnRiesgo() {
		return spnRiesgo;
	}

	public JSpinner getSpnAfectacion() {
		return spnAfectacion;
	}

	public JSpinner getSpnSeveridad() {
		return spnSeveridad;
	}

	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}

	public JButton getBtnEscalar() {
		return btnEscalar;
	}

	public JButton getBtnDespachar() {
		return btnDespachar;
	}
}
