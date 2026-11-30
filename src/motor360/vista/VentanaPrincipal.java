package motor360.vista;

import java.awt.BorderLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.KeyStroke;
import javax.swing.filechooser.FileNameExtensionFilter;

public class VentanaPrincipal extends JFrame {
	private static final long serialVersionUID = 1L;

	public static final String TITULO = "Asistencia Motor 360 - Centro de Control";

	private final PanelTablero panelTablero;

	private final PanelSolicitudes panelSolicitudes;

	private final PanelServicios panelServicios;

	private final PanelUnidades panelUnidades;

	private final PanelTecnicos panelTecnicos;

	private final PanelClientes panelClientes;

	private final PanelInsumos panelInsumos;

	private final PanelHistorial panelHistorial;

	private final JMenuItem itemExportar;

	private final JMenuItem itemSalir;

	private final JMenuItem itemDeshacer;

	private final JMenuItem itemAcercaDe;

	private final JLabel barraEstado;

	public VentanaPrincipal() {
		super(TITULO);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		panelTablero = new PanelTablero();
		panelSolicitudes = new PanelSolicitudes();
		panelServicios = new PanelServicios();
		panelUnidades = new PanelUnidades();
		panelTecnicos = new PanelTecnicos();
		panelClientes = new PanelClientes();
		panelInsumos = new PanelInsumos();
		panelHistorial = new PanelHistorial();

		JTabbedPane pestanas = new JTabbedPane();
		pestanas.addTab("Tablero", panelTablero);
		pestanas.addTab("Solicitudes", panelSolicitudes);
		pestanas.addTab("Rescates", panelServicios);
		pestanas.addTab("Unidades", panelUnidades);
		pestanas.addTab("Técnicos", panelTecnicos);
		pestanas.addTab("Clientes", panelClientes);
		pestanas.addTab("Insumos", panelInsumos);
		pestanas.addTab("Historial", panelHistorial);

		itemExportar = new JMenuItem("Exportar reporte CSV del día...");
		itemSalir = new JMenuItem("Salir");
		itemDeshacer = new JMenuItem("Deshacer última transacción");
		itemDeshacer.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
		itemAcercaDe = new JMenuItem("Acerca de");

		JMenu menuArchivo = new JMenu("Archivo");
		menuArchivo.add(itemExportar);
		menuArchivo.addSeparator();
		menuArchivo.add(itemSalir);
		JMenu menuEdicion = new JMenu("Edición");
		menuEdicion.add(itemDeshacer);
		JMenu menuAyuda = new JMenu("Ayuda");
		menuAyuda.add(itemAcercaDe);
		JMenuBar barraMenu = new JMenuBar();
		barraMenu.add(menuArchivo);
		barraMenu.add(menuEdicion);
		barraMenu.add(menuAyuda);
		setJMenuBar(barraMenu);

		barraEstado = new JLabel("Listo.");
		barraEstado.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));

		getContentPane().setLayout(new BorderLayout());
		getContentPane().add(pestanas, BorderLayout.CENTER);
		getContentPane().add(barraEstado, BorderLayout.SOUTH);

		setSize(1280, 780);
		setLocationRelativeTo(null);
	}

	public void mostrarInformacion(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, TITULO, JOptionPane.INFORMATION_MESSAGE);
	}

	public void mostrarError(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, "Operación no permitida", JOptionPane.WARNING_MESSAGE);
	}

	public boolean confirmar(String mensaje) {
		return JOptionPane.showConfirmDialog(this, mensaje, TITULO,
				JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}

	public File elegirArchivoCSV(String nombreSugerido) {
		JFileChooser selector = new JFileChooser();
		selector.setDialogTitle("Guardar reporte de cierre de jornada");
		selector.setFileFilter(new FileNameExtensionFilter("Archivo CSV (*.csv)", "csv"));
		selector.setSelectedFile(new File(nombreSugerido));
		if (selector.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
			return null;
		}
		File archivo = selector.getSelectedFile();
		if (!archivo.getName().toLowerCase().endsWith(".csv")) {
			archivo = new File(archivo.getParentFile(), archivo.getName() + ".csv");
		}
		return archivo;
	}

	public void setEstado(String texto) {
		barraEstado.setText(texto);
	}

	public PanelTablero getPanelTablero() {
		return panelTablero;
	}

	public PanelSolicitudes getPanelSolicitudes() {
		return panelSolicitudes;
	}

	public PanelServicios getPanelServicios() {
		return panelServicios;
	}

	public PanelUnidades getPanelUnidades() {
		return panelUnidades;
	}

	public PanelTecnicos getPanelTecnicos() {
		return panelTecnicos;
	}

	public PanelClientes getPanelClientes() {
		return panelClientes;
	}

	public PanelInsumos getPanelInsumos() {
		return panelInsumos;
	}

	public PanelHistorial getPanelHistorial() {
		return panelHistorial;
	}

	public JMenuItem getItemExportar() {
		return itemExportar;
	}

	public JMenuItem getItemSalir() {
		return itemSalir;
	}

	public JMenuItem getItemDeshacer() {
		return itemDeshacer;
	}

	public JMenuItem getItemAcercaDe() {
		return itemAcercaDe;
	}
}
