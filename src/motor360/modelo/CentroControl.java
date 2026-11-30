package motor360.modelo;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import motor360.estructuras.Cola;
import motor360.estructuras.ColaPrioridad;
import motor360.estructuras.ListaEnlazada;
import motor360.estructuras.Pila;
import motor360.estructuras.Secuencia;

public class CentroControl {
	public static final String TIPO_OPERACION = "OPERACIÓN";

	public static final String TIPO_REVERSION = "REVERSIÓN";

	public static final String TIPO_SISTEMA = "SISTEMA";

	private final ListaEnlazada<Unidad> unidades;

	private final ListaEnlazada<Tecnico> tecnicos;

	private final ListaEnlazada<Cliente> clientes;

	private final ListaEnlazada<Maletin> maletines;

	private final Cola<Solicitud> colaRegular;

	private final ColaPrioridad<Solicitud> colaPrioritaria;

	private final ListaEnlazada<Solicitud> serviciosActivos;

	private final ListaEnlazada<Solicitud> serviciosSolucionados;

	private final Pila<Maletin> pilaAuditoria;

	private final Pila<Repuesto> pilaRepuestos;

	private final Pila<Transaccion> pilaDeshacer;

	private final ListaEnlazada<RegistroBitacora> bitacora;

	private int consecutivoSolicitud;

	private int consecutivoRepuesto;

	private long turnoLlegada;

	public CentroControl() {
		unidades = new ListaEnlazada<>();
		tecnicos = new ListaEnlazada<>();
		clientes = new ListaEnlazada<>();
		maletines = new ListaEnlazada<>();
		colaRegular = new Cola<>();
		colaPrioritaria = new ColaPrioridad<>();
		serviciosActivos = new ListaEnlazada<>();
		serviciosSolucionados = new ListaEnlazada<>();
		pilaAuditoria = new Pila<>();
		pilaRepuestos = new Pila<>();
		pilaDeshacer = new Pila<>();
		bitacora = new ListaEnlazada<>();
		consecutivoSolicitud = 0;
		consecutivoRepuesto = 0;
		turnoLlegada = 0;
	}

	public Unidad registrarUnidad(String placa, TipoUnidad tipo, Zona zona, NivelDisponibilidad nivel)
			throws ReglaNegocioException {
		String placaLimpia = textoObligatorio(placa, "placa").toUpperCase();
		requerir(tipo, "Debe indicar la categoría de la unidad (regla de negocio 2).");
		requerir(zona, "Debe indicar la zona de operación de la unidad (regla de negocio 2).");
		requerir(nivel, "Debe indicar el nivel de disponibilidad de la unidad (regla de negocio 2).");
		if (buscarUnidadPorPlaca(placaLimpia) != null) {
			throw new ReglaNegocioException("Ya existe una unidad con la placa " + placaLimpia + ".");
		}
		Unidad unidad = new Unidad(placaLimpia, tipo, zona, nivel);
		unidades.agregar(unidad);
		registrarTransaccion("Registro de unidad " + placaLimpia + " con UUID " + unidad.getId(),
				() -> unidades.eliminar(unidad));
		return unidad;
	}

	public void cambiarEstadoUnidad(Unidad unidad, EstadoUnidad nuevo) throws ReglaNegocioException {
		requerir(unidad, "Debe seleccionar una unidad.");
		requerir(nuevo, "Debe seleccionar el nuevo estatus.");
		if (nuevo == EstadoUnidad.ASIGNADA) {
			throw new ReglaNegocioException(
					"Una unidad solo queda asignada al despachar un servicio desde la cola de solicitudes.");
		}
		if (unidad.getEstado() == EstadoUnidad.ASIGNADA) {
			throw new ReglaNegocioException("La unidad " + unidad.getPlaca()
					+ " está asignada a un servicio activo; se libera al solucionar ese servicio (regla de negocio 4).");
		}
		if (unidad.getEstado() == nuevo) {
			throw new ReglaNegocioException("La unidad " + unidad.getPlaca() + " ya está en estado " + nuevo + ".");
		}
		EstadoUnidad anterior = unidad.getEstado();
		unidad.setEstado(nuevo);
		registrarTransaccion("Cambio de estatus de la unidad " + unidad.getPlaca() + ": " + anterior + " -> " + nuevo,
				() -> unidad.setEstado(anterior));
	}

	public void cambiarNivelUnidad(Unidad unidad, NivelDisponibilidad nuevo) throws ReglaNegocioException {
		requerir(unidad, "Debe seleccionar una unidad.");
		requerir(nuevo, "Debe seleccionar el nuevo nivel de disponibilidad.");
		if (unidad.getNivelDisponibilidad() == nuevo) {
			throw new ReglaNegocioException("La unidad " + unidad.getPlaca() + " ya tiene nivel " + nuevo + ".");
		}
		NivelDisponibilidad anterior = unidad.getNivelDisponibilidad();
		unidad.setNivelDisponibilidad(nuevo);
		registrarTransaccion("Cambio de nivel de disponibilidad de la unidad " + unidad.getPlaca() + ": " + anterior
				+ " -> " + nuevo, () -> unidad.setNivelDisponibilidad(anterior));
	}

	public Tecnico registrarTecnico(String identificacion, String nombre, Especialidad especialidad, Zona zona)
			throws ReglaNegocioException {
		String id = textoObligatorio(identificacion, "identificación");
		String nombreLimpio = textoObligatorio(nombre, "nombre");
		requerir(especialidad, "Debe indicar el área de especialidad del técnico (regla de negocio 3).");
		requerir(zona, "Debe indicar el sector de patrullaje del técnico.");
		if (buscarTecnico(id) != null) {
			throw new ReglaNegocioException("Ya existe un técnico con la identificación " + id + ".");
		}
		Tecnico tecnico = new Tecnico(id, nombreLimpio, especialidad, zona);
		tecnicos.agregar(tecnico);
		registrarTransaccion("Registro del técnico " + nombreLimpio + " (" + id + ")", () -> tecnicos.eliminar(tecnico));
		return tecnico;
	}

	public void cambiarEstadoTecnico(Tecnico tecnico, EstadoTecnico nuevo) throws ReglaNegocioException {
		requerir(tecnico, "Debe seleccionar un técnico.");
		requerir(nuevo, "Debe seleccionar el nuevo estado.");
		if (nuevo == EstadoTecnico.EN_SERVICIO) {
			throw new ReglaNegocioException(
					"Un técnico solo queda en servicio al despachar una solicitud desde la cola.");
		}
		if (tecnico.getEstado() == EstadoTecnico.EN_SERVICIO) {
			throw new ReglaNegocioException("El técnico " + tecnico.getNombre()
					+ " está atendiendo un servicio; queda libre al solucionarlo.");
		}
		if (tecnico.getEstado() == nuevo) {
			throw new ReglaNegocioException("El técnico " + tecnico.getNombre() + " ya está en estado " + nuevo + ".");
		}
		EstadoTecnico anterior = tecnico.getEstado();
		tecnico.setEstado(nuevo);
		registrarTransaccion("Cambio de estado del técnico " + tecnico.getNombre() + ": " + anterior + " -> " + nuevo,
				() -> tecnico.setEstado(anterior));
	}

	public Cliente registrarCliente(String documento, String nombre, String telefono, TipoCliente tipo)
			throws ReglaNegocioException {
		String doc = textoObligatorio(documento, "documento");
		String nombreLimpio = textoObligatorio(nombre, "nombre");
		String tel = textoObligatorio(telefono, "teléfono");
		requerir(tipo, "Debe indicar el tipo de cliente.");
		if (buscarCliente(doc) != null) {
			throw new ReglaNegocioException("Ya existe un cliente con el documento " + doc + ".");
		}
		Cliente cliente = new Cliente(doc, nombreLimpio, tel, tipo);
		clientes.agregar(cliente);
		registrarTransaccion("Registro del cliente " + nombreLimpio + " (" + doc + ")", () -> clientes.eliminar(cliente));
		return cliente;
	}

	public Maletin registrarMaletin(String codigo, String contenido) throws ReglaNegocioException {
		String cod = textoObligatorio(codigo, "código").toUpperCase();
		String cont = textoObligatorio(contenido, "contenido");
		if (buscarMaletin(cod) != null) {
			throw new ReglaNegocioException("Ya existe un maletín con el código " + cod + ".");
		}
		Maletin maletin = new Maletin(cod, cont);
		maletines.agregar(maletin);
		registrarTransaccion("Registro del maletín " + cod, () -> maletines.eliminar(maletin));
		return maletin;
	}

	public Solicitud registrarSolicitud(Cliente cliente, TipoIncidente tipoIncidente, Zona zona, String ubicacion,
			String descripcion, int riesgo, int afectacion, int severidad) throws ReglaNegocioException {
		requerir(cliente, "Toda solicitud debe estar vinculada a un cliente registrado (regla de negocio 7).");
		if (!clientes.contiene(cliente)) {
			throw new ReglaNegocioException("El cliente no está registrado en el sistema (regla de negocio 7).");
		}
		requerir(tipoIncidente, "Debe indicar el tipo de incidente.");
		requerir(zona, "Debe indicar la zona del incidente.");
		String ubic = textoObligatorio(ubicacion, "ubicación");
		String desc = descripcion == null ? "" : descripcion.trim();
		if (!PoliticaPrioridad.enRango(riesgo) || !PoliticaPrioridad.enRango(afectacion)
				|| !PoliticaPrioridad.enRango(severidad)) {
			throw new ReglaNegocioException("El riesgo, la afectación vial y la severidad deben estar entre "
					+ PoliticaPrioridad.MINIMO + " y " + PoliticaPrioridad.MAXIMO + ".");
		}
		consecutivoSolicitud++;
		turnoLlegada++;
		String codigo = String.format("SOL-%04d", consecutivoSolicitud);
		Solicitud solicitud = new Solicitud(codigo, turnoLlegada, cliente, tipoIncidente, zona, ubic, desc, riesgo,
				afectacion, severidad);
		boolean critica = PoliticaPrioridad.esCritica(riesgo, afectacion, severidad, cliente.getTipo());
		solicitud.setPrioritaria(critica);
		if (critica) {
			colaPrioritaria.insertar(solicitud);
		} else {
			colaRegular.encolar(solicitud);
		}
		registrarTransaccion("Registro de la solicitud " + codigo + " (" + tipoIncidente + ", puntaje "
				+ solicitud.getPuntaje() + ") en la cola " + (critica ? "prioritaria" : "regular"), () -> {
					if (solicitud.isPrioritaria()) {
						colaPrioritaria.eliminar(solicitud);
					} else {
						colaRegular.eliminar(solicitud);
					}
				});
		return solicitud;
	}

	public void escalarSolicitud(Solicitud solicitud) throws ReglaNegocioException {
		requerir(solicitud, "Debe seleccionar una solicitud de la cola regular.");
		if (solicitud.getEstado() != EstadoSolicitud.PENDIENTE) {
			throw new ReglaNegocioException("Solo se pueden escalar solicitudes pendientes.");
		}
		if (solicitud.isPrioritaria()) {
			throw new ReglaNegocioException("La solicitud " + solicitud.getCodigo() + " ya es prioritaria.");
		}
		int posicion = colaRegular.indiceDe(solicitud);
		if (posicion < 0) {
			throw new ReglaNegocioException("La solicitud no se encuentra en la cola regular.");
		}
		colaRegular.eliminar(solicitud);
		solicitud.setPrioritaria(true);
		solicitud.setEscaladaManualmente(true);
		colaPrioritaria.insertar(solicitud);
		registrarTransaccion("Escalamiento manual de la solicitud " + solicitud.getCodigo() + " a la cola prioritaria",
				() -> {
					colaPrioritaria.eliminar(solicitud);
					solicitud.setPrioritaria(false);
					solicitud.setEscaladaManualmente(false);
					colaRegular.reinsertarEn(posicion, solicitud);
				});
	}

	public Solicitud siguienteSolicitud() {
		if (!colaPrioritaria.estaVacia()) {
			return colaPrioritaria.verFrente();
		}
		return colaRegular.verFrente();
	}

	public void asignarRecursos(Solicitud solicitud, Unidad unidad, Tecnico tecnico, Maletin maletin)
			throws ReglaNegocioException {
		requerir(solicitud, "No hay solicitudes pendientes por despachar.");
		if (solicitud != siguienteSolicitud()) {
			throw new ReglaNegocioException("La solicitud " + solicitud.getCodigo()
					+ " no es la siguiente en turno; las solicitudes se atienden en orden (regla de negocio 10).");
		}
		requerir(unidad, "Debe seleccionar una unidad para el servicio.");
		requerir(tecnico, "Debe seleccionar un técnico para el servicio.");
		if (unidad.getEstado() == EstadoUnidad.MANTENIMIENTO) {
			throw new ReglaNegocioException("La unidad " + unidad.getPlaca()
					+ " está en mantenimiento y no puede asignarse a ningún caso (regla de negocio 6).");
		}
		if (unidad.getEstado() != EstadoUnidad.DISPONIBLE) {
			throw new ReglaNegocioException("La unidad " + unidad.getPlaca()
					+ " ya está asignada a otro servicio (regla de negocio 4).");
		}
		if (tecnico.tieneServicioActivo() || tecnico.getEstado() == EstadoTecnico.EN_SERVICIO) {
			throw new ReglaNegocioException("El técnico " + tecnico.getNombre()
					+ " ya tiene un servicio activo y no puede tener otro (regla de negocio 5).");
		}
		if (tecnico.getEstado() != EstadoTecnico.DISPONIBLE) {
			throw new ReglaNegocioException("El técnico " + tecnico.getNombre() + " está " + tecnico.getEstado() + ".");
		}
		if (maletin != null && maletin.getEstado() != EstadoMaletin.DISPONIBLE) {
			throw new ReglaNegocioException("El maletín " + maletin.getCodigo() + " no está disponible.");
		}
		boolean eraPrioritaria = solicitud.isPrioritaria();
		if (eraPrioritaria) {
			colaPrioritaria.extraer();
		} else {
			colaRegular.desencolar();
		}
		solicitud.setUnidad(unidad);
		solicitud.setTecnico(tecnico);
		solicitud.setMaletin(maletin);
		solicitud.setEstado(EstadoSolicitud.ASIGNADA);
		unidad.setEstado(EstadoUnidad.ASIGNADA);
		tecnico.setEstado(EstadoTecnico.EN_SERVICIO);
		tecnico.setServicioActivo(solicitud);
		if (maletin != null) {
			maletin.setEstado(EstadoMaletin.EN_USO);
		}
		serviciosActivos.agregar(solicitud);
		registrarTransaccion("Despacho de la solicitud " + solicitud.getCodigo() + " con la unidad " + unidad.getPlaca()
				+ " y el técnico " + tecnico.getNombre() + (maletin != null ? " con el maletín " + maletin.getCodigo() : ""),
				() -> {
					serviciosActivos.eliminar(solicitud);
					if (maletin != null) {
						maletin.setEstado(EstadoMaletin.DISPONIBLE);
					}
					tecnico.setServicioActivo(null);
					tecnico.setEstado(EstadoTecnico.DISPONIBLE);
					unidad.setEstado(EstadoUnidad.DISPONIBLE);
					solicitud.setEstado(EstadoSolicitud.PENDIENTE);
					solicitud.setMaletin(null);
					solicitud.setTecnico(null);
					solicitud.setUnidad(null);
					if (eraPrioritaria) {
						colaPrioritaria.insertar(solicitud);
					} else {
						colaRegular.reinsertarEn(0, solicitud);
					}
				});
	}

	public void marcarAtendida(Solicitud solicitud) throws ReglaNegocioException {
		requerir(solicitud, "Debe seleccionar un servicio activo.");
		if (!solicitud.tieneRecursosAsignados()) {
			throw new ReglaNegocioException("La solicitud " + solicitud.getCodigo()
					+ " no puede pasar a atendida porque no tiene recursos asignados (regla de negocio 8).");
		}
		if (solicitud.getEstado() != EstadoSolicitud.ASIGNADA) {
			throw new ReglaNegocioException("Solo un servicio en estado asignada puede pasar a atendida.");
		}
		solicitud.setEstado(EstadoSolicitud.ATENDIDA);
		registrarTransaccion("La solicitud " + solicitud.getCodigo() + " pasa a atendida",
				() -> solicitud.setEstado(EstadoSolicitud.ASIGNADA));
	}

	public void solucionarServicio(Solicitud solicitud) throws ReglaNegocioException {
		requerir(solicitud, "Debe seleccionar un servicio activo.");
		if (solicitud.getEstado() != EstadoSolicitud.ATENDIDA) {
			throw new ReglaNegocioException("El servicio " + solicitud.getCodigo()
					+ " debe estar en estado atendida antes de marcarse como solucionado.");
		}
		int posicion = serviciosActivos.indiceDe(solicitud);
		if (posicion < 0) {
			throw new ReglaNegocioException("El servicio no se encuentra entre los servicios activos.");
		}
		Unidad unidad = solicitud.getUnidad();
		Tecnico tecnico = solicitud.getTecnico();
		Maletin maletin = solicitud.getMaletin();
		serviciosActivos.eliminarEn(posicion);
		solicitud.setEstado(EstadoSolicitud.SOLUCIONADA);
		solicitud.setFechaSolucion(LocalDateTime.now());
		serviciosSolucionados.agregar(solicitud);
		unidad.setEstado(EstadoUnidad.DISPONIBLE);
		tecnico.setServicioActivo(null);
		tecnico.setEstado(EstadoTecnico.DISPONIBLE);
		if (maletin != null) {
			maletin.setEstado(EstadoMaletin.EN_AUDITORIA);
			pilaAuditoria.apilar(maletin);
		}
		registrarTransaccion("Solución del servicio " + solicitud.getCodigo()
				+ (maletin != null ? "; el maletín " + maletin.getCodigo() + " pasa a auditoría" : ""), () -> {
					if (maletin != null) {
						if (pilaAuditoria.verCima() == maletin) {
							pilaAuditoria.desapilar();
						}
						maletin.setEstado(EstadoMaletin.EN_USO);
					}
					tecnico.setEstado(EstadoTecnico.EN_SERVICIO);
					tecnico.setServicioActivo(solicitud);
					unidad.setEstado(EstadoUnidad.ASIGNADA);
					serviciosSolucionados.eliminar(solicitud);
					solicitud.setFechaSolucion(null);
					solicitud.setEstado(EstadoSolicitud.ATENDIDA);
					serviciosActivos.insertarEn(posicion, solicitud);
				});
	}

	public Maletin auditarSiguienteMaletin(boolean reemplazarPieza) throws ReglaNegocioException {
		if (pilaAuditoria.estaVacia()) {
			throw new ReglaNegocioException("No hay maletines esperando auditoría.");
		}
		if (reemplazarPieza && pilaRepuestos.estaVacia()) {
			throw new ReglaNegocioException("No hay repuestos en la pila para reemplazar piezas.");
		}
		Maletin maletin = pilaAuditoria.desapilar();
		Repuesto repuesto = reemplazarPieza ? pilaRepuestos.desapilar() : null;
		maletin.setAuditorias(maletin.getAuditorias() + 1);
		if (repuesto != null) {
			maletin.setPiezasReemplazadas(maletin.getPiezasReemplazadas() + 1);
		}
		maletin.setEstado(EstadoMaletin.DISPONIBLE);
		registrarTransaccion("Auditoría del maletín " + maletin.getCodigo()
				+ (repuesto != null ? " reemplazando una pieza con " + repuesto : " con contenido completo"), () -> {
					maletin.setEstado(EstadoMaletin.EN_AUDITORIA);
					if (repuesto != null) {
						maletin.setPiezasReemplazadas(maletin.getPiezasReemplazadas() - 1);
						pilaRepuestos.apilar(repuesto);
					}
					maletin.setAuditorias(maletin.getAuditorias() - 1);
					pilaAuditoria.apilar(maletin);
				});
		return maletin;
	}

	public Repuesto apilarRepuesto(String nombre) throws ReglaNegocioException {
		String nombreLimpio = textoObligatorio(nombre, "nombre del repuesto");
		consecutivoRepuesto++;
		Repuesto repuesto = new Repuesto(String.format("REP-%04d", consecutivoRepuesto), nombreLimpio);
		pilaRepuestos.apilar(repuesto);
		registrarTransaccion("Ingreso del repuesto " + repuesto + " a la pila", () -> pilaRepuestos.desapilar());
		return repuesto;
	}

	public Repuesto despacharRepuesto() throws ReglaNegocioException {
		if (pilaRepuestos.estaVacia()) {
			throw new ReglaNegocioException("No hay repuestos para despachar.");
		}
		Repuesto repuesto = pilaRepuestos.desapilar();
		registrarTransaccion("Despacho del repuesto " + repuesto, () -> pilaRepuestos.apilar(repuesto));
		return repuesto;
	}

	public Transaccion deshacer() throws ReglaNegocioException {
		if (pilaDeshacer.estaVacia()) {
			throw new ReglaNegocioException("No hay transacciones para deshacer.");
		}
		Transaccion transaccion = pilaDeshacer.desapilar();
		transaccion.deshacer();
		bitacora.agregarAlInicio(new RegistroBitacora(TIPO_REVERSION, "Se deshizo: " + transaccion.getDescripcion()));
		return transaccion;
	}

	public void consolidarHistorial(String motivo) {
		pilaDeshacer.vaciar();
		bitacora.agregarAlInicio(new RegistroBitacora(TIPO_SISTEMA, motivo));
	}

	public int exportarReporteDiario(File archivo) throws ReglaNegocioException, IOException {
		requerir(archivo, "Debe indicar el archivo de destino.");
		ListaEnlazada<Solicitud> deHoy = solucionadasDelDia(LocalDate.now());
		if (deHoy.estaVacia()) {
			throw new ReglaNegocioException("No hay incidencias solucionadas hoy para exportar.");
		}
		ExportadorCSV.exportar(deHoy, archivo);
		bitacora.agregarAlInicio(new RegistroBitacora(TIPO_SISTEMA,
				"Reporte diario exportado con " + deHoy.tamano() + " incidencias en " + archivo.getName()));
		return deHoy.tamano();
	}

	public ListaEnlazada<Solicitud> solucionadasDelDia(LocalDate fecha) {
		return serviciosSolucionados
				.filtrar(s -> s.getFechaSolucion() != null && s.getFechaSolucion().toLocalDate().equals(fecha));
	}

	public ListaEnlazada<Unidad> unidadesDisponibles() {
		return unidades.filtrar(u -> u.getEstado() == EstadoUnidad.DISPONIBLE);
	}

	public ListaEnlazada<Tecnico> tecnicosDisponibles() {
		return tecnicos.filtrar(t -> t.getEstado() == EstadoTecnico.DISPONIBLE && !t.tieneServicioActivo());
	}

	public ListaEnlazada<Maletin> maletinesDisponibles() {
		return maletines.filtrar(m -> m.getEstado() == EstadoMaletin.DISPONIBLE);
	}

	public int contarUnidades(EstadoUnidad estado) {
		return unidades.contar(u -> u.getEstado() == estado);
	}

	public int contarTecnicos(EstadoTecnico estado) {
		return tecnicos.contar(t -> t.getEstado() == estado);
	}

	public Unidad buscarUnidadPorPlaca(String placa) {
		return unidades.buscar(u -> u.getPlaca().equalsIgnoreCase(placa));
	}

	public Tecnico buscarTecnico(String identificacion) {
		return tecnicos.buscar(t -> t.getIdentificacion().equals(identificacion));
	}

	public Cliente buscarCliente(String documento) {
		return clientes.buscar(c -> c.getDocumento().equals(documento));
	}

	public Maletin buscarMaletin(String codigo) {
		return maletines.buscar(m -> m.getCodigo().equalsIgnoreCase(codigo));
	}

	public Secuencia<Unidad> getUnidades() {
		return unidades;
	}

	public Secuencia<Tecnico> getTecnicos() {
		return tecnicos;
	}

	public Secuencia<Cliente> getClientes() {
		return clientes;
	}

	public Secuencia<Maletin> getMaletines() {
		return maletines;
	}

	public Secuencia<Solicitud> getColaRegular() {
		return colaRegular;
	}

	public Secuencia<Solicitud> getColaPrioritaria() {
		return colaPrioritaria;
	}

	public Secuencia<Solicitud> getServiciosActivos() {
		return serviciosActivos;
	}

	public Secuencia<Solicitud> getServiciosSolucionados() {
		return serviciosSolucionados;
	}

	public Secuencia<Maletin> getPilaAuditoria() {
		return pilaAuditoria;
	}

	public Secuencia<Repuesto> getPilaRepuestos() {
		return pilaRepuestos;
	}

	public Secuencia<Transaccion> getPilaDeshacer() {
		return pilaDeshacer;
	}

	public Secuencia<RegistroBitacora> getBitacora() {
		return bitacora;
	}

	private void registrarTransaccion(String descripcion, Reversion reversion) {
		pilaDeshacer.apilar(new Transaccion(descripcion, reversion));
		bitacora.agregarAlInicio(new RegistroBitacora(TIPO_OPERACION, descripcion));
	}

	private String textoObligatorio(String valor, String campo) throws ReglaNegocioException {
		if (valor == null || valor.trim().isEmpty()) {
			throw new ReglaNegocioException("El campo " + campo + " es obligatorio.");
		}
		return valor.trim();
	}

	private void requerir(Object objeto, String mensaje) throws ReglaNegocioException {
		if (objeto == null) {
			throw new ReglaNegocioException(mensaje);
		}
	}
}
