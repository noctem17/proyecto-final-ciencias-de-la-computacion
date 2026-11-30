package motor360.vista;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Formato {
	private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

	private Formato() {
	}

	public static String fechaHora(LocalDateTime fecha) {
		return fecha == null ? "" : fecha.format(FECHA_HORA);
	}

	public static String hora(LocalDateTime fecha) {
		return fecha == null ? "" : fecha.format(HORA);
	}

	public static String siNo(boolean valor) {
		return valor ? "Sí" : "No";
	}

	public static String texto(Object objeto) {
		return objeto == null ? "-" : objeto.toString();
	}
}
