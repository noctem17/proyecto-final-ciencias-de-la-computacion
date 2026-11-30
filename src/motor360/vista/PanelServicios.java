package motor360.vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.Duration;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;

import motor360.estructuras.Secuencia;
import motor360.modelo.Solicitud;

public class PanelServicios extends PanelBase {
	private static final long serialVersionUID = 1L;

	private final JButton btnAtendida;

	private final JButton btnSolucionar;

	private final JButton btnExportar;

	private final ModeloTabla<Solicitud> modeloActivos;

	private final JTable tablaActivos;

	private final ModeloTabla<Solicitud> modeloSolucionados;

	public PanelServicios() {
		modeloActivos = new ModeloTabla<>(
				new String[] { "Código", "Cliente", "Incidente", "Zona", "Ubicación", "Puntaje", "Prioritaria", "Estado",
						"Unidad", "Técnico", "Maletín" },
				(s, i) -> new Object[] { s.getCodigo(), s.getCliente().getNombre(), s.getTipoIncidente(), s.getZona(),
						s.getUbicacion(), s.getPuntaje(), Formato.siNo(s.isPrioritaria()), s.getEstado(),
						s.getUnidad() == null ? "-" : s.getUnidad().getPlaca(),
						s.getTecnico() == null ? "-" : s.getTecnico().getNombre(),
						s.getMaletin() == null ? "Sin maletín" : s.getMaletin().getCodigo() });
		tablaActivos = crearTabla(modeloActivos);

		modeloSolucionados = new ModeloTabla<>(
				new String[] { "Código", "Cliente", "Incidente", "Puntaje", "Unidad", "Técnico", "Registro", "Solución",
						"Duración (min)" },
				(s, i) -> new Object[] { s.getCodigo(), s.getCliente().getNombre(), s.getTipoIncidente(),
						s.getPuntaje(), s.getUnidad().getPlaca(), s.getTecnico().getNombre(),
						Formato.fechaHora(s.getFechaRegistro()), Formato.fechaHora(s.getFechaSolucion()),
						s.getFechaSolucion() == null ? "-"
								: Duration.between(s.getFechaRegistro(), s.getFechaSolucion()).toMinutes() });
		JTable tablaSolucionados = crearTabla(modeloSolucionados);

		btnAtendida = new JButton("Marcar como atendida");
		btnSolucionar = new JButton("Marcar como solucionada");
		btnExportar = new JButton("Exportar reporte CSV del día...");

		JPanel superior = new JPanel(new BorderLayout());
		superior.add(envolver(tablaActivos, "Rescates activos"), BorderLayout.CENTER);
		superior.add(filaDe(btnAtendida, btnSolucionar), BorderLayout.SOUTH);

		JPanel inferior = new JPanel(new BorderLayout());
		inferior.add(envolver(tablaSolucionados, "Incidencias solucionadas"), BorderLayout.CENTER);
		inferior.add(filaDe(btnExportar), BorderLayout.SOUTH);

		JPanel centro = new JPanel(new GridLayout(2, 1, 0, 8));
		centro.add(superior);
		centro.add(inferior);
		add(centro, BorderLayout.CENTER);
	}

	public void mostrarServicios(Secuencia<Solicitud> activos, Secuencia<Solicitud> solucionados) {
		modeloActivos.setDatos(activos);
		modeloSolucionados.setDatos(solucionados);
	}

	public Solicitud getServicioSeleccionado() {
		return modeloActivos.getElemento(tablaActivos.getSelectedRow());
	}

	public JButton getBtnAtendida() {
		return btnAtendida;
	}

	public JButton getBtnSolucionar() {
		return btnSolucionar;
	}

	public JButton getBtnExportar() {
		return btnExportar;
	}
}
