package motor360.vista;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

import motor360.estructuras.Secuencia;
import motor360.modelo.Cliente;
import motor360.modelo.TipoCliente;

public class PanelClientes extends PanelBase {
	private static final long serialVersionUID = 1L;

	private final JTextField txtDocumento;

	private final JTextField txtNombre;

	private final JTextField txtTelefono;

	private final JComboBox<TipoCliente> cmbTipo;

	private final JButton btnRegistrar;

	private final ModeloTabla<Cliente> modelo;

	public PanelClientes() {
		txtDocumento = new JTextField(12);
		txtNombre = new JTextField(12);
		txtTelefono = new JTextField(12);
		cmbTipo = new JComboBox<>(TipoCliente.values());
		btnRegistrar = new JButton("Registrar cliente");

		JPanel formulario = crearFormulario("Nuevo cliente");
		agregarCampo(formulario, 0, "Documento o NIT:", txtDocumento);
		agregarCampo(formulario, 1, "Nombre o razón social:", txtNombre);
		agregarCampo(formulario, 2, "Teléfono:", txtTelefono);
		agregarCampo(formulario, 3, "Tipo de cliente:", cmbTipo);
		agregarFilaCompleta(formulario, 4, btnRegistrar);
		agregarRelleno(formulario, 5);
		formulario.setPreferredSize(new Dimension(300, 0));

		modelo = new ModeloTabla<>(
				new String[] { "Documento", "Nombre", "Teléfono", "Tipo de cliente", "Peso en prioridad" },
				(c, i) -> new Object[] { c.getDocumento(), c.getNombre(), c.getTelefono(), c.getTipo(),
						c.getTipo().getPeso() });
		JTable tabla = crearTabla(modelo);

		add(formulario, BorderLayout.WEST);
		add(envolver(tabla, "Clientes registrados"), BorderLayout.CENTER);
	}

	public void mostrarClientes(Secuencia<Cliente> clientes) {
		modelo.setDatos(clientes);
	}

	public void limpiarFormulario() {
		txtDocumento.setText("");
		txtNombre.setText("");
		txtTelefono.setText("");
		cmbTipo.setSelectedIndex(0);
		txtDocumento.requestFocusInWindow();
	}

	public String getDocumento() {
		return txtDocumento.getText();
	}

	public String getNombre() {
		return txtNombre.getText();
	}

	public String getTelefono() {
		return txtTelefono.getText();
	}

	public TipoCliente getTipo() {
		return (TipoCliente) cmbTipo.getSelectedItem();
	}

	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}
}
