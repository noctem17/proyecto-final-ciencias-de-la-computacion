package motor360.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import motor360.estructuras.Secuencia;
import motor360.modelo.Tecnico;
import motor360.modelo.Unidad;

public class PanelTablero extends PanelBase {
	private static final long serialVersionUID = 1L;

	private static final Color AZUL = new Color(30, 70, 150);

	private final JLabel lblReloj;

	private final JLabel lblSiguiente;

	private final JLabel lblUnidadesDisponibles;

	private final JLabel lblUnidadesAsignadas;

	private final JLabel lblUnidadesTaller;

	private final JLabel lblTecnicosLibres;

	private final JLabel lblTecnicosOcupados;

	private final JLabel lblTecnicosFuera;

	private final JLabel lblPrioritarias;

	private final JLabel lblRegulares;

	private final JLabel lblActivos;

	private final JLabel lblSolucionadas;

	private final JLabel lblAuditoria;

	private final JLabel lblRepuestos;

	private final ModeloTabla<Unidad> modeloUnidades;

	private final ModeloTabla<Tecnico> modeloTecnicos;

	public PanelTablero() {
		lblReloj = new JLabel(" ");
		lblReloj.setFont(lblReloj.getFont().deriveFont(Font.BOLD, 16f));
		lblSiguiente = new JLabel(" ");
		lblSiguiente.setFont(lblSiguiente.getFont().deriveFont(Font.BOLD, 13f));

		lblUnidadesDisponibles = crearValor(RenderizadorEstado.VERDE);
		lblUnidadesAsignadas = crearValor(RenderizadorEstado.NARANJA);
		lblUnidadesTaller = crearValor(RenderizadorEstado.ROJO);
		lblTecnicosLibres = crearValor(RenderizadorEstado.VERDE);
		lblTecnicosOcupados = crearValor(RenderizadorEstado.NARANJA);
		lblTecnicosFuera = crearValor(RenderizadorEstado.ROJO);
		lblPrioritarias = crearValor(RenderizadorEstado.ROJO);
		lblRegulares = crearValor(AZUL);
		lblActivos = crearValor(RenderizadorEstado.NARANJA);
		lblSolucionadas = crearValor(RenderizadorEstado.VERDE);
		lblAuditoria = crearValor(AZUL);
		lblRepuestos = crearValor(AZUL);

		JPanel indicadores = new JPanel(new GridLayout(2, 6, 8, 8));
		indicadores.add(tarjeta("Unidades listas", lblUnidadesDisponibles));
		indicadores.add(tarjeta("Unidades operando", lblUnidadesAsignadas));
		indicadores.add(tarjeta("Unidades en taller", lblUnidadesTaller));
		indicadores.add(tarjeta("Técnicos libres", lblTecnicosLibres));
		indicadores.add(tarjeta("Técnicos en siniestro", lblTecnicosOcupados));
		indicadores.add(tarjeta("Técnicos fuera de turno", lblTecnicosFuera));
		indicadores.add(tarjeta("Solicitudes críticas", lblPrioritarias));
		indicadores.add(tarjeta("Solicitudes regulares", lblRegulares));
		indicadores.add(tarjeta("Rescates activos", lblActivos));
		indicadores.add(tarjeta("Solucionadas hoy", lblSolucionadas));
		indicadores.add(tarjeta("Maletines en auditoría", lblAuditoria));
		indicadores.add(tarjeta("Repuestos en pila", lblRepuestos));

		JPanel encabezado = new JPanel(new BorderLayout(0, 8));
		encabezado.add(filaDe(lblReloj), BorderLayout.NORTH);
		encabezado.add(indicadores, BorderLayout.CENTER);
		encabezado.add(filaDe(lblSiguiente), BorderLayout.SOUTH);

		modeloUnidades = new ModeloTabla<>(new String[] { "Placa", "Categoría", "Estatus", "Zona", "Nivel" },
				(u, i) -> new Object[] { u.getPlaca(), u.getTipo(), u.getEstado(), u.getZona(),
						u.getNivelDisponibilidad() });
		modeloTecnicos = new ModeloTabla<>(new String[] { "Técnico", "Especialidad", "Estado", "Sector", "Servicio" },
				(t, i) -> new Object[] { t.getNombre(), t.getEspecialidad(), t.getEstado(), t.getZona(),
						t.tieneServicioActivo() ? t.getServicioActivo().getCodigo() : "-" });

		JPanel tablas = new JPanel(new GridLayout(1, 2, 8, 0));
		tablas.add(envolver(crearTabla(modeloUnidades), "Estatus de la flota en tiempo real"));
		tablas.add(envolver(crearTabla(modeloTecnicos), "Estatus del personal técnico en tiempo real"));

		add(encabezado, BorderLayout.NORTH);
		add(tablas, BorderLayout.CENTER);
	}

	private static JLabel crearValor(Color color) {
		JLabel valor = new JLabel("0", SwingConstants.CENTER);
		valor.setFont(valor.getFont().deriveFont(Font.BOLD, 28f));
		valor.setForeground(color);
		return valor;
	}

	private static JPanel tarjeta(String titulo, JLabel valor) {
		JPanel tarjeta = new JPanel(new BorderLayout());
		tarjeta.setBorder(BorderFactory.createTitledBorder(titulo));
		tarjeta.add(valor, BorderLayout.CENTER);
		return tarjeta;
	}

	public void setIndicadoresFlota(int disponibles, int asignadas, int mantenimiento) {
		lblUnidadesDisponibles.setText(String.valueOf(disponibles));
		lblUnidadesAsignadas.setText(String.valueOf(asignadas));
		lblUnidadesTaller.setText(String.valueOf(mantenimiento));
	}

	public void setIndicadoresTecnicos(int libres, int enServicio, int fuera) {
		lblTecnicosLibres.setText(String.valueOf(libres));
		lblTecnicosOcupados.setText(String.valueOf(enServicio));
		lblTecnicosFuera.setText(String.valueOf(fuera));
	}

	public void setIndicadoresOperacion(int prioritarias, int regulares, int activos, int solucionadasHoy,
			int auditoria, int repuestos) {
		lblPrioritarias.setText(String.valueOf(prioritarias));
		lblRegulares.setText(String.valueOf(regulares));
		lblActivos.setText(String.valueOf(activos));
		lblSolucionadas.setText(String.valueOf(solucionadasHoy));
		lblAuditoria.setText(String.valueOf(auditoria));
		lblRepuestos.setText(String.valueOf(repuestos));
	}

	public void mostrarActivos(Secuencia<Unidad> unidades, Secuencia<Tecnico> tecnicos) {
		modeloUnidades.setDatos(unidades);
		modeloTecnicos.setDatos(tecnicos);
	}

	public void setReloj(String texto) {
		lblReloj.setText(texto);
	}

	public void setSiguiente(String texto) {
		lblSiguiente.setText(texto);
	}
}
