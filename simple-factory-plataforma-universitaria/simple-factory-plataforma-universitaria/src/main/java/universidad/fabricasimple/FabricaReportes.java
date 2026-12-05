package universidad.fabricasimple;

/**
 * Simple Factory: una clase aparte cuya única tarea es decidir qué reporte
 * concreto crear según un parámetro. Concentra el {@code switch} en un solo lugar;
 * el cliente solo conoce la interfaz {@link GeneradorReporte}.
 *
 * <p>No es el patrón GoF "Factory Method": aquí no hay herencia ni subclases que
 * decidan, solo una condición dentro de un método.</p>
 */
public final class FabricaReportes {

    /** Clase de utilidad: no se instancia. */
    private FabricaReportes() { }

    /** Crea el generador del tipo indicado. */
    public static GeneradorReporte crear(TipoReporte tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de reporte es obligatorio.");
        }
        // Para agregar un formato nuevo: crear la clase y añadir una línea aquí.
        return switch (tipo) {
            case TEXTO -> new ReporteTexto();
            case CSV -> new ReporteCsv();
            case HTML -> new ReporteHtml();
        };
    }

    /** Variante cómoda que recibe el nombre del formato como texto (por ejemplo desde un formulario). */
    public static GeneradorReporte crear(String nombreFormato) {
        return crear(TipoReporte.deNombre(nombreFormato));
    }
}
