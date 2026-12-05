package universidad.fabricasimple;

import java.util.Locale;

/** Formatos de reporte disponibles. */
public enum TipoReporte {
    TEXTO, CSV, HTML;

    /**
     * Convierte un nombre escrito por una persona ("csv", " Html ") en un tipo.
     *
     * @throws IllegalArgumentException si el nombre es nulo o no corresponde a un formato
     */
    public static TipoReporte deNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El formato del reporte no puede ser nulo.");
        }
        try {
            return valueOf(nombre.strip().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Formato de reporte desconocido: " + nombre
                    + ". Formatos válidos: texto, csv, html.");
        }
    }
}
