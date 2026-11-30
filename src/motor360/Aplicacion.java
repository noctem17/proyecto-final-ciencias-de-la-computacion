package motor360;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import motor360.controlador.ControladorPrincipal;
import motor360.modelo.CentroControl;
import motor360.modelo.DatosIniciales;
import motor360.vista.VentanaPrincipal;

public final class Aplicacion {
	private Aplicacion() {
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			} catch (Exception e) {
				System.err.println("No se pudo aplicar la apariencia del sistema: " + e.getMessage());
			}
			CentroControl modelo = new CentroControl();
			DatosIniciales.cargar(modelo);
			VentanaPrincipal vista = new VentanaPrincipal();
			ControladorPrincipal controlador = new ControladorPrincipal(modelo, vista);
			controlador.iniciar();
		});
	}
}
